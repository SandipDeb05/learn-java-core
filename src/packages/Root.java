package packages;

import packages.utility.*;

public class Root{
    static CommonFunctions cf = new CommonFunctions();
    static CommonVariables cv = new CommonVariables();

    public static void main(String[] args){
        System.out.println(cv.TOTAL_DAYS);
        cf.getSum(10, 20);
    }
}
