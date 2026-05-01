/**
 * Non-preemptive priority scheduling algorithm.
 *
 * A higher numerical priority indicates a higher relative priority.
 */
 
import java.util.*;

//IMPLEMENT THE PRIORITY ALGORITHM BELOW
//TAKE A LOOK AT PRIORITYRR.JAVA TO SEE WHAT YOU CAN REUSE HERE
public class Priority implements Algorithm
{
    private List<Task> queue;
    private Task currentTask;

    public Priority(List<Task> queue) {
        this.queue = queue;
    }

    // Simulate CPU schedule using Priority Scheduling
    public void schedule() {
        System.out.println("Priority Scheduling \n");

        // Loop until empty
        int c = 0;
        while (!queue.isEmpty()) {
            // AGE task after period of time
            c = ++c % 10;
            if (c == 0) AgeTasks();

            // Pick next task using Priority Scheduling
            currentTask = pickNextTask();
            
            // Run Task
            CPU.run(currentTask, currentTask.getBurst());
            currentTask.setBurst(0);

            System.out.println("Task " + currentTask.getName() + " finished.\n");
            // Remove Finished task
            queue.remove(currentTask);
        }
    }
    
            // Pick next task using Priority Scheduling
    public Task pickNextTask() {
        int highestIndex = 0;
        Task highestTask = queue.get(highestIndex);
        int highestPriority = highestTask.getPriority();

        for (int i = 1; i < queue.size(); i++) {
            if (queue.get(i).getPriority() > highestPriority) {
                // we have a new high priority task
                highestIndex = i;
                highestPriority = queue.get(i).getPriority();
            }
        }

        highestTask = queue.get(highestIndex);

        return highestTask;
    }

    private void AgeTasks(){
        for(int i = 0; i < queue.size(); i++){
            Task t = queue.get(i);
            t.setPriority(t.getPriority() + 1);
        }
    }
}
