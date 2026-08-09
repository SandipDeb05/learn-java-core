package oops.inheritance;

class Teacher{
    public void printDetails(){
        System.out.println("Teacher Details");
    }
    public void printSchool(){
        System.out.println("The School");
    }
}

class ScienceTeacher extends Teacher{
    @Override
    public void printDetails(){
        System.out.println("Science Teacher Details");
    }
}

public class Root{
    public static void main(String[] args){
        ScienceTeacher st = new ScienceTeacher();
        st.printDetails();
        st.printSchool();
    }
}
