package top.starwindv.acadia.structures.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Holder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.starwindv.acadia.Acadia;
import top.starwindv.acadia.structures.AcadiaPlacementState;
import top.starwindv.acadia.utils.AcadiaCommand;

import java.util.Optional;

public class GateToAcadia {
	private static final String STRUCTURE_NAME = "acadia_v1";
	public static final Logger LOGGER = LoggerFactory.getLogger(Acadia.MOD_ID);
    public static ResourceLocation id = new ResourceLocation(Acadia.MOD_ID, STRUCTURE_NAME);

	public void init() {
		ServerWorldEvents.LOAD.register((server, world) -> {
			if (world.dimension() != Level.OVERWORLD) return;

			AcadiaPlacementState state = AcadiaPlacementState.get(world);
			if (state.get(STRUCTURE_NAME) != null) {
				LOGGER.info("[Acadia] Target already known: {}", state.get(STRUCTURE_NAME).targetPos());
				return;
			}

			BlockPos target = findSnowyPlains(world);
			if (target != null) {
				state.setTarget(STRUCTURE_NAME, target);
				LOGGER.info("[Acadia] Target computed and stored for '{}': {}", STRUCTURE_NAME, target);
			} else {
				LOGGER.warn("[Acadia] No snowy_plains found near spawn!");
			}
		});

		ServerPlayConnectionEvents.JOIN.register(
            (
                handler,
                sender,
                server
            ) -> {
			ServerLevel overworld = server.getLevel(Level.OVERWORLD);
			if (overworld == null) return;

			AcadiaPlacementState state = AcadiaPlacementState.get(overworld);
			AcadiaPlacementState.Entry entry = state.get(STRUCTURE_NAME);

			if (entry != null && entry.placed()) return;

			if (entry == null) {
				BlockPos target = findSnowyPlains(overworld);
				if (target != null) {
					state.setTarget(STRUCTURE_NAME, target);
				} else {
					LOGGER.warn("[Acadia] No target found at join time!");
					return;
				}
			}

			BlockPos target = state.get(STRUCTURE_NAME).targetPos();
			LOGGER.info("[Acadia] Player joined, placing '{}' at {}", STRUCTURE_NAME, target);

			StructureTemplateManager manager = server.getStructureManager();

			Optional<StructureTemplate> templateOpt = manager.get(id);

			if (templateOpt.isEmpty()) {
				LOGGER.error("[Acadia] Template '{}' not found!", id);
				return;
			}

			StructurePlaceSettings data = new StructurePlaceSettings();
			templateOpt.get().placeInWorld(overworld, target, target, data, overworld.getRandom(), 3);
			state.markPlaced(STRUCTURE_NAME);
			LOGGER.info("[Acadia] Structure '{}' placed at {}", STRUCTURE_NAME, target);
		});

		CommandRegistrationCallback.EVENT.register(
            (
                dispatcher,
                registryAccess,
                environment
            ) -> AcadiaCommand.of("acadia")
            .then("locate", locate -> locate
                .then("struct", struct -> struct
                    .argumentExecutes("name", StringArgumentType.word(), this::executeLocate)
                )
            )
            .register(dispatcher));

		LOGGER.info("[Acadia Structure] GateToAcadia Initialized");
	}

	private int executeLocate(CommandContext<CommandSourceStack> context) {
		String name = StringArgumentType.getString(context, "name");
		CommandSourceStack source = context.getSource();

		ServerLevel overworld = source.getLevel();
		AcadiaPlacementState state = AcadiaPlacementState.get(overworld);
		AcadiaPlacementState.Entry entry = state.get(name);

		if (entry == null) {
			source.sendFailure(
                Component.literal("Unknown structure: '" + name + "'")
            );
			return 0;
		}
		if (!entry.placed()) {
			source.sendFailure(Component.literal("Structure '" + name + "' has not been placed yet."));
			return 0;
		}

		ServerPlayer player = source.getPlayer();
		if (player == null) {
			source.sendFailure(Component.literal("This command can only be used by a player."));
			return 0;
		}

		BlockPos target = entry.targetPos();
		int distance = (int) Math.sqrt(player.getOnPos().distSqr(target));
		String coordStr = target.getX() + ", " + target.getY() + ", " + target.getZ();

		if (source.hasPermission(2)) {
            MutableComponent coordText = Component.literal(coordStr)
				.withStyle(style -> style
					.withClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,
						"/tp @p " + target.getX() + " " + target.getY() + " " + target.getZ()))
					.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
						Component.literal("Click to fill /tp command")))
					.withColor(ChatFormatting.AQUA)
					.withUnderlined(true));

			source.sendSuccess(() ->
				Component.literal("Structure '" + name + "' found at ")
					.append(coordText)
					.append(Component.literal(" (distance: " + distance + " blocks)")),
				false);
		} else {
			source.sendSuccess(() -> Component.literal(
				"Structure '" + name + "' found at " + coordStr +
				" (distance: " + distance + " blocks)"
			), false);
		}

		return 1;
	}

	private static BlockPos findSnowyPlains(ServerLevel world) {
		ResourceKey<Biome> snowPlains = ResourceKey.create(Registries.BIOME, new ResourceLocation("minecraft", "snowy_plains"));
		BlockPos spawn = world.getSharedSpawnPos();
		int cx = spawn.getX() >> 4;
		int cz = spawn.getZ() >> 4;

		LOGGER.info("[Acadia] Searching for snowy_plains from spawn ({}, {}), chunk ({}, {})",
			spawn.getX(), spawn.getZ(), cx, cz);

		for (int r = 0; r <= 300; r++) {
			for (int d = -r; d <= r; d++) {
				int[][] edges = {{cx + d, cz - r}, {cx + d, cz + r}, {cx - r, cz + d}, {cx + r, cz + d}};
				for (int[] e : edges) {
					BlockPos pos = new BlockPos(e[0] * 16, 290, e[1] * 16);
					Holder<Biome> biome = world.getBiome(pos);
					if (biome.is(snowPlains)) {
						LOGGER.info("[Acadia] Found snowy_plains at chunk ({}, {}), pos {}", e[0], e[1], pos);
						return pos;
					}
				}
			}
		}
		return null;
	}
}
