package advance_java.misc;

@FunctionalInterface
interface Story{
    void show(int i);
}

@FunctionalInterface
interface Grammar{
    String english(String str);
}

//class Books{
//    public void show(){
//        System.out.println("Book show");
//    }
//}

public class Annotations{
    public static void main(String[] args){
        Story sb = new Story(){
            public void show(int i){
                System.out.println("Hello" + i);
            }
        };

        Story sf = (int i) -> System.out.println("Hellos" + i);

        //        sb.show(12);
        //        sf.show(10);

        Grammar gm = (String str) -> "Hello " + str;

        System.out.println(gm.english("Sandip"));
    }
}
