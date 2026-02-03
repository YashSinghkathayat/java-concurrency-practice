package collections;

import java.util.HashSet;
import java.util.TreeSet;

public class SetComparisonDemo {
    public static void main(String[] args) {
        HashSet<Integer> newHashset = new HashSet<>();
        newHashset.add(2);
        newHashset.add(888);
        newHashset.add(44);
        newHashset.add(2);
        newHashset.add(277);

        TreeSet<Integer> newTreeset = new TreeSet<>();
        newTreeset.add(54);
        newTreeset.add(2);
        newTreeset.add(44);
        newTreeset.add(2);
        newTreeset.add(277);


        System.out.println("HashSet output (no order): " + newHashset);
        System.out.println("TreeSet output (sorted): " + newTreeset);


        int size = 100000;

        long start = System.currentTimeMillis();
        for (int i = 0; i < size; i++) {
            newHashset.add(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("HashSet add time: " + (end - start) + " ms");

        start = System.currentTimeMillis();
        for (int i = 0; i < size; i++) {
            newTreeset.add(i);
        }
        end = System.currentTimeMillis();
        System.out.println("TreeSet add time: " + (end - start) + " ms");
    }
}
