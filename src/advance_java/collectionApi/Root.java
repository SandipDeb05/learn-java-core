package advance_java.collectionApi;

import java.util.*;

//class Demo{
//    public ArrayList<String>[] sortNames(ArrayList<String>[] names){
//        Comparator<String[]> com = (str1, str2) -> {
//            if(str1.length > str2.length) return -1;
//            else return 1;
//        };
//        return Collections.sort(names);
//    }
//}

class Student{
    int age;
    String name;
    public Student(int age, String name){
        this.age = age;
        this.name = name;
    }
    @Override
    public String toString(){
        return "Student{" + "age=" + age + ", name='" + name + '\'' + '}';
    }
}

public class Root{
    public static void main(String[] args){
        //        Comparator<Integer> comp = (i, j) -> {
        //            if(i % 10 > j % 10) return 1;
        //            else return -1;
        //        };
        //
        //        List<Integer> list = new ArrayList<>();
        //        list.add(49);
        //        list.add(21);
        //        list.add(85);
        //        list.add(12);
        //
        //        Collections.sort(list, comp);
        //        System.out.println(list);

        Comparator<Student> studentComp = (s1, s2) -> s1.age - s2.age;
        List<Student> students = new ArrayList<>();
        students.add(new Student(25, "Sandip"));
        students.add(new Student(21, "Jane"));
        students.add(new Student(28, "William"));
        students.add(new Student(24, "Jacob"));
        Collections.sort(students, studentComp);
        for(Student s : students){
            System.out.println(s);
        }
    }
}
