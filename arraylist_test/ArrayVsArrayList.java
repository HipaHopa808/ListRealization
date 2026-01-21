package array_list_practice.practice.arraylist_test;

import java.util.ArrayList;
import java.util.List;

public class ArrayVsArrayList {
    public static void main(String[] args) {
        String[] friendsArray =  new String[4];

        String[] friendsArray2 = {"Jack","John","Cris","Luke"};

        List<String> array = new ArrayList<>();
        array.add("1");
        array.add("2");
        array.add("3");
        array.add("4");

        Object[] array1 = array.toArray();



    }
}
