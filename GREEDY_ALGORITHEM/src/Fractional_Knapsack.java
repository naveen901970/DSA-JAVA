import java.sql.Array;
import java.text.CompactNumberFormat;
import java.util.Arrays;
import java.util.Comparator;

/*
 * Given the weights and values of N items, put these items in a knapsack of capacity W to get the maximum total value in the knapsack.

value = [60, 100, 120]
weight = [10, 20, 30]
W = 50
ans = 240


 */

public class Fractional_Knapsack {
    
    public static void main(String[] args) {
        int value[]={60,100,120};
        int waight[]={10,20,30};
        int capacity=50;

        double ratio[][]=new double[value.length][2];

        for(int i=0;i<value.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=value[i]/(double)waight[i];

        }

        ///asending order
         Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));

         int fnal=0;

         for(int i=ratio.length-1;i>=0;i--){
            int index= (int) ratio[i][0];
            if(capacity>=waight[index]){
                fnal=fnal+value[index];
                capacity-=waight[index];

            }else{
                fnal+=(ratio[i][1]*capacity);
                capacity=0;
                break;
            }

         }
         System.out.println("the final value is="+fnal);



    }
}
