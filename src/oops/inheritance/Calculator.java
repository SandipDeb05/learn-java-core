package oops.inheritance;

public class Calculator extends ScientificCalculator{
    String name;
    public Calculator(String name){
        this.name = name;
    }

    public int addByTwo(int a, int b){
        return a + b;
    }
    public int subByTwo(int a, int b){
        return a - b;
    }
}
