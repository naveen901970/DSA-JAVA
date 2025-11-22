import java.util.*;

public class JobSequencing {
    


    static class jobs {
    
        int id;
        int JobDeadline;
        int Profit;

        public jobs(int i,int jobs,int profit ){
            this.id=i;
            this.JobDeadline=jobs;
            this.Profit=profit;

        }
    }

    public static int[] javacoins;

    public static void main(String[] args) {
        
int[][] job = {
    {4, 20},
    {1, 10},
    {1, 40},
    {1, 30}
};

ArrayList<jobs> jobinfo=new ArrayList<>();
for(int i=0;i<job.length;i++){
     jobinfo.add(new jobs(i, job[i][0], job[i][1]));;
}

jobinfo.sort((a, b) -> b.Profit - a.Profit);////in desecnding order;
ArrayList<Integer> sequence=new ArrayList<>();

int time=0;
for(int i=0;i<jobinfo.size();i++){
    jobs inf=jobinfo.get(i);
    if(inf.JobDeadline >time){
        time++;
        sequence.add(inf.id);


    }
}

System.out.println("the maximum jobs:"+sequence.size());
int profit=0;
for (int i=0;i<sequence.size();i++) {
    System.out.println(sequence.get(i));
    profit+=job[sequence.get(i)][1];
}
System.out.println("the totel profit is:-"+profit);

    }

    
}
////
/// Question Name
// Job Sequencing with Deadlines (Greedy Algorithm)

// Problem Statement
// Given a set of n jobs where each job has a deadline and a profit associated with it, schedule the jobs in such a way that:

// Only one job can be scheduled at a time.

// A job must be completed on or before its deadline.

// The goal is to maximize the total profit.

// Return the order of jobs that should be performed.

// Example
// Input:

// css
// Copy
// Edit
// Job   Deadline   Profit
// A        4         20
// B        1         10
// C        1         40
// D        1         30
// Output:

// mathematica
// Copy
// Edit
// C D A
// (One possible optimal sequence with max profit)

// Pseudocode
// csharp
// Copy
// Edit
// function JobSequencing(jobs):
//     // jobs is a list of (id, deadline, profit)

//     // Step 1: Sort jobs in descending order of profit
//     sort jobs by profit in descending order

//     // Step 2: Find the maximum deadline
//     maxDeadline = max(jobs.deadline)

//     // Step 3: Create an array to store scheduled jobs
//     schedule = array of size maxDeadline, filled with null

//     // Step 4: Iterate through jobs
//     for each job in jobs:
//         // Find a free slot before job's deadline
//         for slot = job.deadline - 1 down to 0:
//             if schedule[slot] is empty:
//                 schedule[slot] = job.id
//                 break

//     // Step 5: Output scheduled jobs
//     return schedule without null values