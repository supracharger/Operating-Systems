/**
 * Non-preemptive priority scheduling algorithm using RR.
 *
 * This algorithm will run tasks according to round-robin scheduling.
 */
 
import java.util.*;

//IMPLEMENT THE RR ALGORITHM BELOW
//TAKE A LOOK AT PRIORITYRR.JAVA TO SEE WHAT YOU CAN REUSE HERE
public class RR implements Algorithm
{
    public static final int QUANTUM = 10;

    private List<Task> queue;
    private Task currentTask;
    private int ix = -1;

    public RR(List<Task> queue) {
        this.queue = queue;
    }

    // Simulate CPU schedule using RR Scheduling
    public void schedule() {
        System.out.println("RR Scheduling \n");

        // Loop until no more tasks
        while (!queue.isEmpty()) {
            currentTask = pickNextTask();

            // if there is another task in the queue
            // that has the same or equal priority, run
            // the current task for at most a time quantum
            int burst = Math.min(currentTask.getBurst(), QUANTUM);

            // execute the current task on the CPU
            CPU.run(currentTask, burst);

            // Reduce the burst of the current task
            currentTask.setBurst(currentTask.getBurst() - burst);
            
            // If task is finished remove from queue
            if (currentTask.getBurst() == 0) {
                System.out.println("Task " + currentTask.getName() + " finished.\n");
                queue.remove(currentTask);
            }
        }
    }

    // Select next task using RR
    public Task pickNextTask() {
        // Ensure if size gets smaller it doesn't skip tasks
        int size = queue.size();
        if (ix + 1 > size)
            size = ix + 1;
        // Increment to next revolving window task
        ix = ++ix % size;
        // Next Task to Run
        return queue.get(ix);
    }
}
