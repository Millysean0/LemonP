package commands;

/**
 * Result object returned after executing a terminal command.
 */
public class CommandResult {
    private boolean success;
    private String message;
    private boolean triggersNextChapter;
    private boolean triggersEnding;

    public CommandResult(boolean success, String message) {
        this(success, message, false, false);
    }

    public CommandResult(boolean success, String message, boolean triggersNextChapter, boolean triggersEnding) {
        this.success = success;
        this.message = message;
        this.triggersNextChapter = triggersNextChapter;
        this.triggersEnding = triggersEnding;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public boolean isTriggersNextChapter() {
        return triggersNextChapter;
    }

    public boolean isTriggersEnding() {
        return triggersEnding;
    }
}
