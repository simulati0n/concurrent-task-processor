/**
 * Immutable result container for completed tasks.
 * Using a record provides automatic immutability and thread-safety.
 */
public record TaskResult(int taskId, String message) {}
