package array_list_practice.practice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class Runner {
    public static void main(String[] args) {
        List<Integer> list = new MyArrayList<>();
        ListInfo.printListInfo(list);

        //Добавление элементов (Create)
        for (int i = 1; i <= 100; i++) {
            list.add(i);
        }

        ListInfo.printListInfo(list);

        //Чтение элементов (Read)
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println(list.indexOf(100));

        ListInfo.printListInfo(list);

        //Обновление элементов (Update)
        list.set(17,100);

        ListInfo.printListInfo(list);

        //Удаление элементов (Delete)
        for (int i = 0; i < list.size(); i++) {
            if(i % 2 == 0) {
                list.remove(i);
            }
        }
        ListInfo.printListInfo(list);

    }


}
