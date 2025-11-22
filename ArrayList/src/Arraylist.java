import java.util.ArrayList;

public class Arraylist{

    public static int Bruteforcemethod(ArrayList<Integer> Container) {

        int Max=Integer.MIN_VALUE;
        for(int i=0;i<Container.size();i++){
            for(int j=i+1;j<Container.size();j++){
                int ht=Math.min(Container.get(i),Container.get(j));
                int  width=j-i;
                int area=ht*width;
                Max=Math.max(Max,area);
            }
        }
        return Max;

        
            

        
    }
















    public static void main(String[] args) throws Exception {
        ArrayList<Integer> Container=new ArrayList<>();
        Container.add(1);
        Container.add(8);
        Container.add(6);
        Container.add(2);
        Container.add(5);
        Container.add(4);
        Container.add(8);
        Container.add(3);
        Container.add(7);


        System.out.println(Bruteforcemethod(Container));

    }
}
