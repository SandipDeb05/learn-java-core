package advance_java.collectionApi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class LearnArrayList{
    public static void main(String[] args){
        Collection<Integer> nums = new ArrayList<Integer>();
        List<Integer> counts = new ArrayList<Integer>();
        nums.add(1);
        nums.add(2);
        counts.add(3);
        counts.add(4);
        for(int x : nums){
            System.out.println(x);
        }
        System.out.println(counts.get(2));
    }
}
