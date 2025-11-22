import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Indian_Coins_Min_Change {
    
    public static void main(String[] args) {
         Integer[] coins = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
         int value=590;

            Arrays.sort(coins, Collections.reverseOrder());
            ArrayList<Integer> resultCoins=new ArrayList<>();
            int count=0;

            for(int i=0;i<coins.length;i++){
                if(value>=coins[i]){
                    while (coins[i]<=value) {
                        count++;
                        resultCoins.add(coins[i]);
                        value-=coins[i];

                    }
                }

            }
              System.out.println("Coins used: " + resultCoins);
        System.out.println("Total coins: " + count);
    }
}
