package oops.polymorphism;

class User{
    final double MASS_EARTH = 12 * 10e5;
    String[] pages = {"/profle", "/settings", "/payments"};

    public void payment(){
        System.out.println("User payment");
    }
    public final void printAuthor(){
        System.out.println("Sandip Deb");
    }
    public String toString(){
        return (MASS_EARTH + " sandip");
    }

}

class Member extends User{
    public void payment(){
        System.out.println("Member payment");
    }
    public void showCourse(){
        System.out.println("Course x");
    }
}

final class Admin extends Member{

}

public class Root{
    public static void main(String[] args){
        User mb = new Member(); // dynamic method dispatch
        mb.payment();
        System.out.println(mb.MASS_EARTH);

        Member mb1 = new Member();
        mb1.printAuthor();
        System.out.println(mb1);

        User mb2 = new Member();
        Member mb2a = (Member) mb2;
        mb2a.showCourse();
    }
}
