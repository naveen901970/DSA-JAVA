import java.sql.Array;
import java.util.*;

/*
 * Min Absolute Difference Pairs

Given two arrays A and B of equal length n. Pair each element of array A to an element in array B, such that sum S of absolute differences of all the pairs is minimum.

Case 1: |1-2| + |2-1| + |3-3| = 1 + 1 + 0 = 2 ✅✅
Case 2: |1-3| + |2-1| + |3-2| = 2 + 1 + 1 = 4 ✅
Case 3: |1-1| + |2-2| + |3-3| = 0 + 0 + 0 = 0

A = [1, 2, 3]
B = [2, 1, 3]

ans = 0
 */

public class Min_Absolute_Difference_Pairs {
    

    public static void main(String[] args) {
        
        int A[]={1,2,3};
        int B[]={2,1,3};
        Arrays.sort(A);
        Arrays.sort(B);

        int differnce=0;

        for(int i=0;i<A.length;i++){
            differnce=Math.abs(A[i]-B[i]);
        }

        System.out.println("The totel difference is pairs:="+differnce);
    }

}
