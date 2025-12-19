/**
 * Demonstration of concurrent task processing using a thread pool.
 * Tasks are submitted and processed as they complete, showcasing
 * efficient parallel execution patterns.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("Starting Multithreaded Task Processor...\n");

        int taskCount = 10;
        // Create processor with 4 worker threads
        TaskProcessor processor = new TaskProcessor(4, taskCount);

        System.out.println("Submitting tasks...");
        System.out.flush(); // Ensure immediate output
        for (int i = 1; i <= taskCount; i++) {
            processor.submitTask(i);
        }

        System.out.println("\nProcessing tasks...");
        System.out.flush(); // Ensure immediate output
        processor.processTasks();

        System.out.println("\nShutting down executor...");
        processor.shutdown();

        System.out.println("\n" + "=".repeat(40));
        System.out.println("RESULTS");
        System.out.println("=".repeat(40));
        System.out.println("Completed tasks: " + processor.getCompletedCount());

        processor.getResults().forEach((taskId, message) ->
            System.out.println("Task " + taskId + " -> " + message)
        );
    }
}
