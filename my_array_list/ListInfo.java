package array_list_practice.practice.my_array_list;

import java.util.List;

public final class ListInfo {
    public static void printListInfo(List list){
        if(list != null){
            System.out.println(list.toString() + ", current size: "+ list.size());
        }
    }
}
