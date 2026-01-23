package array_list_practice.practice;

import array_list_practice.practice.chained_list.ChainedList;
import array_list_practice.practice.my_array_list.ListInfo;

import java.util.LinkedList;
import java.util.List;

public class Runner {
    public static void main(String[] args) {
        ChainedList<Double> chainedList = new ChainedList<>();
//        chainedList.remove(0);

        System.out.println(chainedList.getSize());
        System.out.println(chainedList);
        chainedList.add(1.0);

        System.out.println(chainedList.getSize());
        System.out.println(chainedList);

        for (double i = 1; i <= 1000; i++) {
            chainedList.add(i);
        }


        System.out.println(chainedList.getSize());
        System.out.println(chainedList);
        chainedList.add(1001,12.0);
        chainedList.remove(0);
        chainedList.add(23.0);
        chainedList.remove(22);
        System.out.println(chainedList.indexOf(23.0));
        System.out.println(chainedList);
        System.out.println(chainedList.get(101));
        System.out.println(chainedList.indexOf(101.0));
        chainedList.set(9,11111.0);
        chainedList.add(2, 777.0);
        System.out.println(chainedList);
        System.out.println(chainedList.get(0));



    }
}
