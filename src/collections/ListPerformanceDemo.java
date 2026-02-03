package collections;

import java.util.ArrayList;
import java.util.LinkedList;


public class ListPerformanceDemo {
    public static void main(String[] args) {
        ArrayList<String> newArrayList = new ArrayList<>();
        newArrayList.add("Yash");
        newArrayList.add("Parag");
        newArrayList.add("Shantanu");
        newArrayList.add("kapil");
        System.out.println(newArrayList.get(1));


        LinkedList<String> newLinkedList = new LinkedList<>();
        newLinkedList.add("Yash");
        newLinkedList.add("Parag");
        newLinkedList.add("Shantanu");
        newLinkedList.add("kapil");
        System.out.println(newLinkedList.get(1));
        newLinkedList.add(1,"Aman");
        System.out.println(newLinkedList.get(1));



    }
}
