
public class Leargest{
     public static int largestelement(int array[],int i ,int maxnum){
        if(i==array.length){
            return maxnum;
        }
        if(maxnum<array[i]){
            maxnum=array[i];
        }
        return largestelement(array, i+1, maxnum);

     }


    public static void main(String[] args){
        int array[]={2,4,3,7,19,5,17};
       int num= largestelement(array ,0,-1);
       System.err.println(num);
    }
}