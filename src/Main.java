import java.util.Arrays;

public class Main{
    public static void main(String[] args){
        //        Calculator res1 = new Calculator(5, 10);
        //        System.out.println(res1.getMultiplication());
        //        System.out.println(res1.getSum());

        //        int[] ages = {1, 2, 3, 4, 5};
        //        char[] names = new char[5];
        //        names[0] = 'a';

        //        int[][] matrix = new int[3][4];
        //
        //        for(int i = 0; i < 3; i++){
        //            for(int j = 0; j < 4; j++){
        //                matrix[i][j] = (int) (Math.random() * 10);
        //            }
        //        }
        //
        //        for(int i = 0; i < 3; i++){
        //            for(int j = 0; j < 4; j++){
        //                System.out.print(matrix[i][j] + " ");
        //            }
        //            System.out.println();
        //        }

        //        for(int age : ages){
        //            System.out.println(age);
        //        }
        //        for(char name : names){
        //            System.out.println(name);
        //        }

        Student sandip = new Student(44, 62, "Sandip Deb");
        Student john = new Student(23, 73, "John Doe");
        Student jane = new Student(53, 88, "Jane Doe");

        Student[] students = {sandip, john, jane};

        for(Student s : students){
            System.out.println(s.name + " " + s.rollNumber + " " + s.marks);
        }

    }
}

class Student{
    int rollNumber;
    int marks;
    String name;

    public Student(int rollNumber, int marks, String name){
        this.rollNumber = rollNumber;
        this.marks = marks;
        this.name = name;
    }

    public void printDetails(){
        System.out.println(rollNumber);
        System.out.println(marks);
        System.out.println(name);
    }
}

class Calculator{
    private final int num1;
    private final int num2;

    public Calculator(int a, int b){
        num1 = a;
        num2 = b;
    }

    public int getSum(){
        return num1 + num2;
    }
    public int getMultiplication(){
        return num1 * num2;
    }

}
