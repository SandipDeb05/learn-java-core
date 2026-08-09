package advance_java.interfaces;

interface Note{
    int age = 0;
    String area = "ARR";
    void show();
    void config();
}

interface Important{
    String Secret();
}

class Science implements Note, Important{
    public void show(){
    }
    public void config(){
    }
    public String Secret(){
        return "SEC";
    }
}

public class Root{
    public static void main(String[] args){
        Science sc = new Science();
        sc.config();
        System.out.println(Science.age);
    }
}
