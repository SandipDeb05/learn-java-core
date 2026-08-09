package advance_java.collectionApi;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.Set;

public class LearnSet{
    public static void main(String[] args){
        Set<String> st = new TreeSet<>();
        st.add("a");
        st.add("b");
        st.add("a");
        System.out.println(st);
    }
}
