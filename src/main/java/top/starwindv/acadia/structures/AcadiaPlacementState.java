package top.starwindv.acadia.structures;


import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ListTag;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;
import top.starwindv.acadia.utils.INBTBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


@SuppressWarnings("unused")
public class AcadiaPlacementState extends SavedData implements INBTBuilder {

    public record Entry(BlockPos targetPos, boolean placed) {
    }

	private final Map<String, Entry> structures = new HashMap<>();

	public Entry get(String name) {
		return structures.get(name);
	}

	public Set<String> names() {
		return structures.keySet();
	}

	public void setTarget(String name, BlockPos pos) {
		structures.put(name, new Entry(pos, false));
		this.setDirty();
	}

	public void markPlaced(String name) {
		Entry old = structures.get(name);
		if (old != null) {
			structures.put(name, new Entry(old.targetPos, true));
			this.setDirty();
		}
	}

	@Override
	public @NotNull CompoundTag save(CompoundTag nbt) {
		ListTag list = new ListTag();
		for (var e : structures.entrySet()) {
            BlockPos p = e.getValue().targetPos;
			list.add(
                nbt()
                    .put("name", e.getKey())
                    .putInt("x", p.getX())
                    .putInt("y", p.getY())
                    .putInt("z", p.getZ())
                    .put("placed", e.getValue().placed)
                    .build()
            );
		}
		nbt.put("structures", list);
		return nbt;
	}

	public static AcadiaPlacementState fromNbt(CompoundTag nbt) {
		AcadiaPlacementState state = new AcadiaPlacementState();
		ListTag list = nbt.getList("structures", Tag.TAG_COMPOUND);
		for (Tag elem : list) {
			CompoundTag item = (CompoundTag) elem;
			String name = item.getString("name");
			BlockPos pos = new BlockPos(item.getInt("x"), item.getInt("y"), item.getInt("z"));
			boolean placed = item.getBoolean("placed");
			state.structures.put(name, new Entry(pos, placed));
		}
		return state;
	}

	public static AcadiaPlacementState get(ServerLevel world) {
		return world.getDataStorage().computeIfAbsent(
			AcadiaPlacementState::fromNbt,
			AcadiaPlacementState::new,
			"acadia_structure_placement"
		);
	}
}
