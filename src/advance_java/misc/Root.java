package advance_java.misc;

abstract class Car{
    public abstract void drive();
    public void playMusic(){
        System.out.println("Music");
    }
}

class WagonR extends Car{
    @Override
    public void drive(){

    }
}

class School{
    String name;
    public void print(){
        System.out.println("In S print");
    }
    class CommonRoom{
        public void config(){
            System.out.println("In CR config");
        }
    }
}

class University{
    public void show(){
        System.out.println("show");
    }

}

enum Status{
    Pending, Success, Rejected
}

enum Laptop{
    MacBook(2000), HP(4000), Dell(1000);
    private int price;
    private Laptop(int price){
        this.price = price;
    }
    public int getPrice(){
        return price;
    }
    public void setPrice(int price){
        this.price = price;
    }
}

public class Root{

    public static void main(String[] args){
        School cam = new School();
        cam.print();
        School.CommonRoom cr = cam.new CommonRoom();
        cr.config();

        University uni = new University(){
            // anonymous class
            public void show(){
                System.out.println("UNI show");
            }
        };
        uni.show();
        Status s = Status.Pending;
        System.out.println(Status.Pending);
        System.out.println(s.ordinal());
        if(s == Status.Pending){
            System.out.println("its pending");
        }
        Laptop lap = Laptop.Dell;
        System.out.println(lap.getPrice());
    }
}
