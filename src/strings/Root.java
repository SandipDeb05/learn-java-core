package strings;

public class Root{
    public static void main(String[] args){
        StringBuffer sBuffer = new StringBuffer("Sandip"); // 16 bytes
        sBuffer.append(" Deb");
        System.out.println(sBuffer.length());

        StringBuilder sBuilder = new StringBuilder("John");
        sBuilder.append(" Doe");
        System.out.println(sBuilder);
    }
}
