import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class ChocolateCuttingProblem {
    

    public static void main(String[] args) {
        int n=4;int m=6;
        Integer vericalcuts[]={2,1,3,1,4};//m-1
        Integer Horizentalcuts[]={4,1,2};//n-1
      
        Arrays.sort( vericalcuts, Collections.reverseOrder());
       
        Arrays.sort(Horizentalcuts, Collections.reverseOrder());
        int H=0;int V=0;

        int hp=1; int vp=1;
        int cost=0;


        while(V<vericalcuts.length && H<Horizentalcuts.length ){
            if(vericalcuts[V]<=Horizentalcuts[H]){
                cost+=(Horizentalcuts[H]*vp);
                hp++;
                H++;
                
            }else{
                 cost+=(vericalcuts[V]*hp);
                vp++;
                V++;
            };

        }
         while (V<vericalcuts.length) {
             cost+=(vericalcuts[V]*hp);
                vp++;
                V++;
            };
             while (H<Horizentalcuts.length) {
             cost+=(Horizentalcuts[H]*vp);
                hp++;
                H++;
             };

             System.out.println("The min cost for cutting :"+cost);
         



    }
}
