package top.starwindv.acadia.utils;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

import java.util.function.Consumer;

@SuppressWarnings("unused")
public class AcadiaCommand {

	private final ArgumentBuilder<CommandSourceStack, ?> node;

	private AcadiaCommand(ArgumentBuilder<CommandSourceStack, ?> node) {
		this.node = node;
	}

	/** Create a root literal node, e.g. "acadia" */
	public static AcadiaCommand of(String name) {
		return new AcadiaCommand(Commands.literal(name));
	}

	/** Add a literal child with optional sub-commands via lambda */
	public AcadiaCommand then(String literal, Consumer<AcadiaCommand> sub) {
		AcadiaCommand child = new AcadiaCommand(Commands.literal(literal));
		sub.accept(child);
		this.node.then(child.node);
		return this;
	}

	/** Add a literal child without sub-commands (leaf) */
	public AcadiaCommand thenExecutes(String literal, Command<CommandSourceStack> handler) {
		AcadiaCommand child = new AcadiaCommand(Commands.literal(literal));
		child.node.executes(handler);
		this.node.then(child.node);
		return this;
	}

	/** Add an argument child (no handler yet, allows further chaining) */
	public <T> AcadiaCommand argument(String name, ArgumentType<T> type) {
		AcadiaCommand child = new AcadiaCommand(Commands.argument(name, type));
		this.node.then(child.node);
		return child;
	}

	/** Add an argument child with handler (leaf) */
	@SuppressWarnings("UnusedReturnValue")
    public <T> AcadiaCommand argumentExecutes(String name, ArgumentType<T> type, Command<CommandSourceStack> handler) {
		AcadiaCommand child = new AcadiaCommand(Commands.argument(name, type));
		child.node.executes(handler);
		this.node.then(child.node);
		return this;
	}

	/** Attach handler to current node, return self for continued chaining */
	public AcadiaCommand executes(Command<CommandSourceStack> handler) {
		this.node.executes(handler);
		return this;
	}

	/** Register the root node to the dispatcher */
	@SuppressWarnings("unchecked")
	public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register((LiteralArgumentBuilder<CommandSourceStack>) this.node);
	}
}
