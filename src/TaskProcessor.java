import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * TaskProcessor demonstrates concurrent task execution using ExecutorService
 * and CompletionService. It processes tasks as they complete (not necessarily
 * in submission order), which is useful for parallel processing scenarios.
 */
public class TaskProcessor {

    private final ExecutorService executor;
    // CompletionService allows retrieving completed tasks as they finish,
    // regardless of submission order - key for efficient parallel processing
    private final CompletionService<TaskResult> completionService;
    // Thread-safe map for storing results from multiple threads
    private final Map<Integer, String> results;
    // Atomic counter ensures thread-safe increment operations
    private final AtomicInteger completedCount;
    private final int taskCount;

    public TaskProcessor(int threadPoolSize, int taskCount) {
        this.executor = Executors.newFixedThreadPool(threadPoolSize);
        this.completionService = new ExecutorCompletionService<>(executor);
        this.results = new ConcurrentHashMap<>();
        this.completedCount = new AtomicInteger();
        this.taskCount = taskCount;
    }

    public void submitTask(int taskId) {
        completionService.submit(new Task(taskId));
    }

    /**
     * Processes all submitted tasks, retrieving results as they complete.
     * Uses CompletionService.take() which blocks until a task finishes,
     * allowing efficient processing of tasks in completion order rather than
     * submission order.
     */
    public void processTasks() {
        for (int i = 0; i < taskCount; i++) {
            try {
                // Blocks until a task completes, returns the first available result
                Future<TaskResult> future = completionService.take();
                TaskResult result = future.get();

                // ConcurrentHashMap operations are thread-safe
                results.put(result.taskId(), result.message());
                // AtomicInteger ensures thread-safe increment without synchronization
                completedCount.incrementAndGet();

                System.out.println(
                    "Task " + result.taskId() + " completed: " + result.message()
                );

            } catch (ExecutionException e) {
                // Task execution failed - log but continue processing other tasks
                System.err.println("Task failed: " + e.getCause());
            } catch (InterruptedException e) {
                // Restore interrupt status and exit processing loop
                Thread.currentThread().interrupt();
                System.err.println("Task processing interrupted");
                break; // Exit loop when interrupted
            }
        }
    }

    /**
     * Gracefully shuts down the executor service with a timeout.
     * Attempts graceful shutdown first, then forces shutdown if tasks don't complete.
     */
    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                // Force shutdown if tasks don't complete within timeout
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public Map<Integer, String> getResults() {
        return results;
    }

    public int getCompletedCount() {
        return completedCount.get();
    }
}
