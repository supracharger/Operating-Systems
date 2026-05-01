/**
 ******
NAME:       Robert (Andrew) Quaife
ID:         ******
LAB:        2
DUE:        April 24, 2026
******
 
 * The Bank
 * Bankers algorithm to be thread safe & keep in safe state otherwise denied.
*/



public class BankImpl implements Bank
{
	private int n;			// the number of threads in the system
	private int m;			// the number of resources

	private int[] available; 	// the amount available of each resource 
	private int[][] maximum; 	// the maximum demand of each thread 
	private int[][] allocation;	// the amount currently allocated to each thread	
	private int[][] need;		// the remaining needs of each thread		

	/**
	 * Create a new bank with resources.
	 */
	public BankImpl(int[] resources) {
		// m is the number of resources
		m = resources.length;
		n = TestBankers.NUMBER_OF_CUSTOMERS;

		// initialize the resources array
		available = new int[m];
		System.arraycopy(resources,0,available,0,m);

		// create the array for storing the maximum demand by  each thread
		maximum = new int[TestBankers.NUMBER_OF_CUSTOMERS][];
		allocation = new int[TestBankers.NUMBER_OF_CUSTOMERS][];
		need = new int[TestBankers.NUMBER_OF_CUSTOMERS][];
	}

	/**
	 * This method is invoked by a thread when it enters the system. It records
	 * its maximum demand with the bank.
	 */
	public void addCustomer(int threadNum, int[] maxDemand) {
		maximum[threadNum] = new int[m];
		allocation[threadNum] = new int[m];
		need[threadNum] = new int[m];

		System.arraycopy(maxDemand, 0, maximum[threadNum], 0, maxDemand.length);
		System.arraycopy(maxDemand, 0, need[threadNum], 0, maxDemand.length);
	}

	/**
	 * Outputs the state for each thread
	 */

	public void getState() {
		System.out.print("Available = \t[");
		for (int i = 0; i < m-1; i++)
			System.out.print(available[i]+" ");
		System.out.println(available[m-1]+"]");
		
		System.out.print("\nAllocation = ");
		for (int i = 0; i < n; i++) {
			System.out.print("\t[");
			for (int j = 0; j < m-1; j++)
				System.out.print(allocation[i][j]+" ");
			System.out.print(allocation[i][m-1]+"]");
		}
		
		//Do the same for "Max"
		System.out.print("\nMax = \t");
		for (int i = 0; i < n; i++) {
			System.out.print("\t[");
			for (int j = 0; j < m - 1; j++)
				System.out.print(maximum[i][j] + " ");
			System.out.print(maximum[i][m - 1] + "]");
		}
		
		//Do the same for "Need"
		for (int i = 0; i < n; i++) {
			System.out.print("\t[");
			for (int j = 0; j < m - 1; j++)
				System.out.print(need[i][j] + " ");
			System.out.print(need[i][m - 1] + "]");
		}

		System.out.println();
	}


	/**
	 * Determines whether granting a request results in leaving
	 * the system in a safe state or not.
	 *
	 * @return  true - the system is in a safe state.
	 * @return  false - the system is NOT in a safe state.
	 */
	private boolean isSafeState (int threadNum, int[] request) {
		System.out.print("\n Customer # " + threadNum + " requesting ");
		for (int i = 0; i < m; i++) System.out.print(request[i] + " ");

		System.out.print("Available = ");
		for(int i = 0; i < m; i++)
			System.out.print(available[i] + "  ");

		// first check if there are sufficient resources available
		for(int i = 0; i < m; i++)
			if (request[i] > available[i]) {
				System.err.println("INSUFFICIENT RESOURCES");
				return false;
			}

		// ok, they're are. Now let's see if we can find an ordering of threads to finish
		boolean[] canFinish = new boolean[n];
		for(int i = 0; i < n; i++)
			canFinish[i] = false;

		// copy the available matrix to avail
		int[] avail = new int[m];
		System.arraycopy(available,0,avail,0,available.length);

		// less indexing for performance
		int[] needThread = need[threadNum];
		int[] allocThread = allocation[threadNum];
		// Now decrement avail by the request.
		// Temporarily adjust the value of need for this thread.
		// Temporarily adjust the value of allocation for this thread.
		for (int i = 0; i < m; i++) {
			int req = request[i];
			avail[i] -= req;
			needThread[i] -= req;
			allocThread[i] += req;
 		}
		
		/**
		 * Now try to find an ordering of threads so that
		 * each thread can finish.
		 */

		System.out.print("Trying to find a possible ordering: ");
		for (int i = 0; i < n; i++) {
			// first find a thread that can finish
			for (int j = 0; j < n; j++) {
				if (canFinish[j]) continue;		// continue already finished
				boolean temp = true;
				int[] needT = need[j];
				// See if thread is safe to run: temp=true
				for (int k = 0; k < m; k++)
					if (needT[k] > avail[k]){
						temp = false;
						break;
					}
				if (temp) { // if this thread can finish
					canFinish[j] = true;			// Mark finished
					System.out.print(j + " ");
					int[] allocT = allocation[j];	// less indexing for performance
					for (int x = 0; x < m; x++)
						avail[x] += allocT[x];		// update allocation
				}
			}
		}

		// restore the value of need and allocation for this thread
		for (int i = 0; i < m; i++) {
			int req = request[i];
			needThread[i] += req;
			allocThread[i] -= req;
 		}

		// now go through the boolean array and see if all threads could complete
		for (int i = 0; i < n; i++)
			if (!canFinish[i]) 
				return false;
		return true;
	}

	/**
	 * Make a request for resources. This is a blocking method that returns
	 * only when the request can safely be satisfied.
	 *
	 * @return  true - the request is granted.
	 * @return  false - the request is not granted.
	 */

	public synchronized boolean requestResources(int threadNum, int[] request)  {
		int[] needThread = need[threadNum];

		for (int i = 0; i < m; i++) {
			if (request[i] > needThread[i]) {
				System.out.println("Request exceeds need");
				return false;
			}
		}
		// Exit: if put in unsafe state
		if (!isSafeState(threadNum,request)) {
			//System.out.println("Customer # " + threadNum + " is denied.");
			return false;
		}

		int[] allocThread = allocation[threadNum];

		// if it is safe, allocate the resources to thread threadNum 
		for (int i = 0; i < m; i++) {
			int req = request[i];
			available[i] -= req;
			allocThread[i] += req;
			needThread[i] -= req;
		}
		return true;
	}


	/**
		
	NOTE!!!!!: The signature for this method is the same as the one above !!! So it can't be implemented!!

	 * Make a request for resources. This is a blocking method that returns
	 * only when the request can safely be satisfied.
	 *
	 * @return  true - the request is granted.
	 * @return  false - the request is not granted.

	public synchronized void requestResources(int threadNum, int[] request) throws InterruptedException {
		while (!isSafeState(threadNum,request))
			wait();

		// if it is safe, allocate the resources to thread threadNum 
		//for loop here... {
                        //something here...
			//something here...
			//something here...
		}
                System.out.println("Customer # " + threadNum + " using resources.");
                 System.out.print("Available = ");
                //for loop here...
                    System.out.print(available[i] + "  ");
	}
	 */

	/**
	 * Release resources
	 *
	 * @param int[] release - the resources to be released.
	 */
	public  synchronized void releaseResources(int threadNum, int[] release)  {
		System.out.print("\n Customer # " + threadNum + " releasing ");
		for (int i = 0; i < m; i++) System.out.print(release[i] + " ");

		int[] needThread = need[threadNum];
		int[] allocThread = allocation[threadNum];

		for (int i = 0; i < m; i++) {
			int rel = release[i];
			if (rel > allocThread[i]){
				System.out.print("Invalid release request\n");
				return;
			}
			available[i] += rel;
			allocThread[i] -= rel;
			needThread[i] += rel;
		}

		System.out.print("Available = ");
		for (int i = 0; i < m; i++)
			System.out.print(available[i] + "  ");

		System.out.print("Allocated = [");
		for (int i = 0; i < m; i++)
			System.out.print(allocThread[i] + "  "); 
		System.out.print("]"); 

		// there may be some threads that can now proceed
		//notifyAll();
	}

}
