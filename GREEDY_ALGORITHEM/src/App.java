// You are given n activities with their start and end times. Select the maximum number of activities 
// that can be performed by a single person, assuming that a person can only work on a single activity at a
//  time. Activities are sorted according to end time.

// start = [10, 12, 20]
// end = [20, 25, 30]

// ans = 2 (A0 & A2)

// problem was
// int start[]=[1,3,0,5,8,5];
// int end[]=[2,4,6,7,9,9];

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;

public class App {
    public static void main(String[] args) throws Exception {
        
            int start[]={1,3,0,5,8,5};
            int end[]={2,4,6,7,9,9};
            int maxact=0;

            int activity[][]=new int[start.length][3];
            for(int i=0;i<start.length;i++){
                activity[i][0]=i;
                activity[i][1]=start[i];

                activity[i][2]=end[i];
            }

            //lamda sorting
            Arrays.sort(activity,Comparator.comparingDouble(o->o[2]));

            LinkedList<Integer> ans= new LinkedList<>();
            maxact=1;

            ans.add(activity[0][0]);
            int lastintex=activity[0][2];

            for(int i=1;i<start.length;i++){
                if(activity[i][1]>=lastintex){
                    
                    ans.add(activity[i][0]);
                    lastintex=activity[i][2];
                    maxact++;
                }
            }

            System.out.println("The number of activity are:-"+maxact);
            for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }

            



    }
}
/*
 * import java.util.ArrayList;
import java.util.LinkedList;

public class App {
    public static void main(String[] args) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};
        int maxact = 1;

        LinkedList<Integer> ans = new LinkedList<>();
        ans.add(0);
        int lastintex = end[0];

        for (int i = 1; i < start.length; i++) {
            if (start[i] >= lastintex) {
                ans.add(i);
                lastintex = end[i];
                maxact++;
            }
        }

        System.out.println("The number of activities are: " + maxact);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
    }
}

 */