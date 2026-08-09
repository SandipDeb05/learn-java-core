package advance_java.exceptions;

public class Root{
    public static void main(String[] args){
        int i = 0, j = 0;
        try{
            throw new NewException("Its New exception");
        } catch(ArithmeticException | NewException e){
            System.out.println(e.getMessage());
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Daam");
        }
        System.out.println("Bye");
    }
}
