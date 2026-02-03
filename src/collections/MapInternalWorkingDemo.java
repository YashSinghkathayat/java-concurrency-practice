package collections;

import java.util.HashMap;
import java.util.Map;

public class MapInternalWorkingDemo {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();


        map.put("Java", 1);
        map.put("Spring", 2);
        map.put("Java", 3);

        System.out.println("After key overwrite: " + map);


        map.put(null, 100);
        map.put(null, 200);

        System.out.println("After null key insert: " + map);



        String key1 = new String("API");
        String key2 = new String("API");

        map.put(key1, 500);
        map.put(key2, 600);

        System.out.println("After equals/hashCode check: " + map);
    }
}
