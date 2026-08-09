package advance_java.stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Root{
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(4, 5, 3, 7, 2);
        //        int sum = 0;
        //        for(int n : nums){
        //            if(n % 2 == 0){
        //                n = n * 2;
        //                sum = sum + n;
        //            }
        //
        //        }
        //        System.out.println(sum);

        //        for(int i = 0; i < nums.size(); i++){
        //            System.out.println(nums.get(i));
        //        }

        //        for(int n : nums){
        //            System.out.println(n);
        //        }

        //        nums.forEach((n) -> System.out.println(n));

        //        Consumer<Integer> con = System.out::println;
        //        nums.forEach(con);

        Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter((n) -> n % 2 == 0);
        Stream<Integer> s3 = s2.map(n -> n * 2);

        int res = nums.stream().filter(n -> n % 2 == 0).map(n -> n * 2).reduce(0, (c, e) -> c + e);
        System.out.println(res);
        //        s3.forEach(System.out::println);

    }
}
