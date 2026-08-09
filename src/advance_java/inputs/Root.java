package advance_java.inputs;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Root{
    public static void main(String[] args) throws Exception{
        //        int num = System.in.read();
        //        System.out.println(num);

        //        InputStreamReader isr = new InputStreamReader(System.in);
        //        BufferedReader bf = new BufferedReader(isr);
        //        int number = Integer.parseInt(bf.readLine()); // string to int
        //        System.out.println(number);
        //        bf.close();

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(num);
    }
}
