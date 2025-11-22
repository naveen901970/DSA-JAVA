import java.util.Arrays;
import java.util.Comparator;
/*\
 * Max Length Chain of Pairs

You are given n pairs of numbers. In every pair, the first number is always smaller than the second number.
A pair (c, d) can come after pair (a, b) if b < c.

Find the longest chain which can be formed from a given set of pairs.

pairs =
(5, 24)
(39, 60)
(5, 28)
(27, 40)
(50, 90)

ans = 3


 */

public class MaxLengthChainOfPairs {

    public static void main(String[] args) {
        

      int[][] pairs = {
    {5, 24},
    {39, 60},
    {5, 28},
    {27, 40},
    {50, 90}
};
Arrays.sort(pairs,Comparator.comparingDouble(o->o[1]));
int anss[]=new int[pairs.length];
int ans=1;

int lastindex=pairs[0][1];

 System.out.print("Pairs in Max Chain: [" + Arrays.toString(pairs[0]));
for(int  i=1;i<pairs.length;i++){
    if(pairs[i][0]>lastindex){
       ans++;
       System.out.print(", " + Arrays.toString(pairs[i]));
       lastindex=pairs[i][1];

    }
}
 System.out.println("]");
System.out.println("The Max Length Chain Of Pairs is :-"+ans);




    }
    
}
