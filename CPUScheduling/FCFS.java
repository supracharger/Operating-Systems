/**
 * FCFS scheduling algorithm.
 */
 
import java.util.*;

public class FCFS implements Algorithm
{
    private List<Task> queue;
    private Task currentTask;

    private int tasksRun;

    public FCFS(List<Task> queue) {
        this.queue = queue;

        tasksRun = queue.size();
    }

    // Simulate CPU schedule using SJF
    public void schedule() {
        System.out.println("FCFS Scheduling \n");

        // Loop until no more tasks
        while (!queue.isEmpty()) {
            //Pick next task using FCFS
            currentTask = pickNextTask();
            
            // Run Task
            CPU.run(currentTask, currentTask.getBurst());

            // remove the task
            queue.remove(currentTask);
        }
    }

    //Pick next task using FCFS
    public Task pickNextTask() {
        return queue.get(0);
    }
}
