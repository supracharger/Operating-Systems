/**
 * SJF scheduling algorithm.
 */
 
import java.util.*;

public class SJF implements Algorithm
{
    private List<Task> queue;
    private Task currentTask;

    private int tasksRun;

    public SJF(List<Task> queue) {
        this.queue = queue;

        tasksRun = queue.size();
    }

    // Simulate CPU schedule using SJF Scheduling
    public void schedule() {
        System.out.println("SJF Scheduling\n");

        // Loop until no tasks left
        while (!queue.isEmpty()) {
            // Pick next task using SJF
            currentTask = pickNextTask();
            
            // Run the task
            CPU.run(currentTask, currentTask.getBurst());
        
            // now remove the task
            queue.remove(currentTask);
        }
    }

    // Select next task using SJF
    public Task pickNextTask() {
        int best = Integer.MAX_VALUE;
        int bestix = -1;
        // Loop each task in queue
        for(int i = 0; i < queue.size(); i++)
        {
            Task t = queue.get(i);
            if (t.getBurst() < best)
            {
                // Bubble up the minimum cpu burst
                if (bestix > 0){
                    var tp = queue.get(bestix);
                    queue.remove(bestix);
                    queue.add(0, tp);
                }
                // Save min so far
                best = t.getBurst();
                bestix = i;
            }
        }
        // Return minimum cpu burst task
        return queue.get(bestix);
    }
}
