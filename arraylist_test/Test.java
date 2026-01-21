package array_list_practice.practice.arraylist_test;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        int[] array = new int[3];
        for (int i = 0; i < 3; i++) {
            array[i] = 1;
        }

        //Cогласно конвенции, лучше ссылаться на List<>
        List<Integer> list =  new ArrayList<Integer>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        System.out.println(list);

        //Проводим много удалений, можем спокойно поменять на LinkedList (предварительно скопировав

        list.remove(5); // [1,2,3,4,5] - просто сжимаем размер массива - [1,2,3,4]
        list.remove(2);
        // ^^^[1,2,3,4,5] - 1. Удаляется элемент по индексу 2 [1,2, ,4,5] (по сути, индексу присваивается значение null)
        // 2. [1,2,4,5] - размер массива уменьшается на единицу, и все элементы которые
        // были справа от удаляемого элемента, смещаются влево на один шаг
        System.out.println(list);


        System.out.println(list.get(0));
        System.out.println(list.get(8));

        System.out.println(list.size());

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));

        }

        for (Integer i : list) {
            System.out.println(i);
        }



    }
}
