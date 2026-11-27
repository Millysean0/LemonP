package commands;

import core.GameState;

/**
 * Interface defining a CLI terminal command.
 * Satisfies the OOP requirement for interfaces and polymorphism.
 */
public interface TerminalCommand {
    /**
     * Executes the command with arguments against the current game state.
     */
    CommandResult execute(GameState state, String[] args);

    /**
     * Returns the command name/keyword (e.g., "INSPECT", "APPROVE").
     */
    String getCommandName();

    /**
     * Returns a brief description of what the command does.
     */
    String getDescription();

    /**
     * Returns the usage pattern (e.g., "INSPECT [#ID]").
     */
    String getUsage();
}
