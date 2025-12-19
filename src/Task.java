import java.util.concurrent.Callable;

/**
 * Task represents a unit of work that can be executed concurrently.
 * Implements Callable to allow execution via ExecutorService.
 */
public class Task implements Callable<TaskResult> {

    private final int taskId;

    public Task(int taskId) {
        this.taskId = taskId;
    }

    /**
     * Executes the task and returns a result.
     * This method will be called by worker threads from the thread pool.
     */
    @Override
    public TaskResult call() throws Exception {
        long startTime = System.currentTimeMillis();
        System.out.println(
            "Task " + taskId + " executed by " + Thread.currentThread().getName()
        );

        Thread.sleep(300); // Simulate work
        
        long processingTime = System.currentTimeMillis() - startTime;
        String message = String.format(
            "Task %d processed successfully in %dms by %s",
            taskId, processingTime, Thread.currentThread().getName()
        );

        return new TaskResult(taskId, message);
    }
}
