public class  kandanes_sum_subarry {
    public static void kadanemaxsubarray(int  numbers[]) {
      
        int cs=0;
        int Ms=Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            cs=cs+numbers[i];
           
            if(cs<0){
               cs=0;
            }
            Ms=Math.max(cs, Ms);
    
        }
     //When the there is all negative numbers it will work if pasitive also it will work      
    // int cs=numbers[0];
    // int Ms=numbers[0];
    // for (int i = 1; i < numbers.length; i++) {
    //     cs=Math.max(numbers[i], cs+numbers[i]);
    //     Ms=Math.max(cs, Ms);
       
       

    // }
    
        System.out.println("The Maximum sum= "+Ms);
         
     }
    
        public static void main(String[] args) throws Exception {
            int numbers[]={-1,-2,6,-1,3};
            // maxsubarrays(numbers);
            kadanemaxsubarray( numbers) ;
        }
    }
    
//=======================Kadane's Algorithm with Indices==============================
// public class MaxSubarrayWithIndices {
//     public static void kadaneWithIndices(int[] nums) {
//         int maxSum = nums[0];
//         int currentSum = nums[0];
//         int start = 0, tempStart = 0, end = 0;

//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] > currentSum + nums[i]) {
//                 currentSum = nums[i];
//                 tempStart = i;
//             } else {
//                 currentSum += nums[i];
//             }

//             if (currentSum > maxSum) {
//                 maxSum = currentSum;
//                 start = tempStart;
//                 end = i;
//             }
//         }

//         System.out.println("Max Sum: " + maxSum);
//         System.out.println("Subarray: [" + start + " to " + end + "]");
//     }

//     public static void main(String[] args) {
//         int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//         kadaneWithIndices(arr);
//     }
// }
