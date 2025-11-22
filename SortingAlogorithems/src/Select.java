public class Select {


     public static class Car{
        public void drive(int carspeed){
            System.out.println("the car speed is "+carspeed);
        }
        public void drive(int carspeed,String model){
            System.out.println("the carspeed is"+carspeed+"the car model  was "+model);
        }
    }
    public static void main(String[] args) {
        Car c=new Car();
        c.drive(91);
        c.drive(13,"naveen");

    }
    
}
