package advance_java.collectionApi;

import java.util.HashMap;
import java.util.Map;

public class LearnMap{
    public static void main(String[] args){
        Map<String, String> map = new HashMap<>();
        map.put("a", "a");
        map.put("b", "b");
        map.put("a", "x");

        System.out.println(map);
        System.out.println(map.keySet());
    }
}
