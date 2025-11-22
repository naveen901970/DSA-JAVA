public class DuplicateCheking {

    public static boolean DuplicateCheking(int nums []) {
        for (int i = 0; i < nums.length ; i++) {

            for (int j = 0; j < nums.length; j++) {
              if (i != j && nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String args[]) {
        int nums[] = { 12, 3, 8, 4,2,6,1,8,9};

        System.out.println(DuplicateCheking(nums));
        
    }

}