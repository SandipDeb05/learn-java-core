package oops.encapsulation;

class Human{
    private int age;
    private String name;
    static String scientificName = "Homo Sapience";
    static String id;

    static{
        id = "01";
    }

    public Human(){

    }
    public Human(int age, String name){
        this.age = age;
        this.name = name;

    }

    static void printDetails(){
        System.out.println(scientificName + " v0.1.1");
    }
    static void printHumanDetails(Human human){
        System.out.println(human.name + " " + human.age);
    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
}

class School{
    public School(){

    }
    public void show(){
        System.out.println("In School Show");
    }
}

public class Root{
    public static void main(String[] args){
        Human sd = new Human(28, "Sandip");
        System.out.println(sd.getAge() + " " + sd.getName());
        sd.setName("Sandip Deb");
        System.out.println(sd.getAge() + " " + sd.getName());

        Human jd = new Human();
        jd.setAge(54);
        jd.setName("John Doe");
        System.out.println(jd.getAge() + " " + jd.getName());

        System.out.println(Human.scientificName);
        Human.printDetails();
        Human.printHumanDetails(sd);

        new School().show(); // anonymous object
    }
}
