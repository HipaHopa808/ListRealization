package array_list_practice.practice.arraylist_test;

import java.util.Arrays;

public class ArrayExampleOld<T>{
    private T[] content;
    private int length;

    public ArrayExampleOld() {
        this.content = (T[]) new Object[0];
    }

    public ArrayExampleOld(T[] content) {
        this.content = content;
        this.length = this.content.length;
    }

    public void add(T item) {
        //Проверка добавляемого элемента на null
        checkAddedItemNull(item);
        //проверка, существует ли массив элементов в content
        if (length == 0) {
            //Создаем новый массив элементов T и присваиваем его content
            this.content = (T[]) new Object[10];
            //Добавляем элемент в массив content
            this.content[0] = item;
            //Присваиваем length новое значение длины массива
            this.length++;

        } else {
            //Создаем новый массив размерностью больше предыдущего на 1 элемент
            T[] newArray = (T[]) new Object[length + 1];
            //Добавляем элементы старого массива в новый
            for (int i = 0; i < length; i++) {
                newArray[i] = this.content[i];
            }
            //Добавляем новый элемент на последний индекс нового массива
            newArray[length] = item;
            //Присваиваем content новый массив
            this.content = newArray;
            //Присваиваем length новое значение длины массива
            this.length = content.length;

        }
    }

    public void add(int index, T item) {
        //Проверка на null
        checkAddedItemNull(item);
        //проверка, существует ли массив элементов в content
        if (length == 0 && index == 0) {
            //Создаем новый массив элементов T
            this.content = (T[]) new Object[1];
            //Добавляем элемент в массив content
            this.content[0] = item;
            //Проверка, что индекс лежит в допустимых пределах
        } else if (index < length && index >= 0) {
            //Создаем новый массив
            T[] newArray = (T[]) new Object[length + 1];
            //Создаем временный массив для хранения среза элементов старого массива
            // от индекса вставляемого элемента до конца старого массива
            T[] tempArray = (T[]) new Object[length - index];
            //Сохраняем часть старого массива после индекса вставляемого элемента во временный массив
            for (int i = index; i < length; i++) {
                tempArray[i - index] = content[i];
            }
            //Записываем начало старого массива в новый массив
            for (int i = 0; i < index; i++) {
                newArray[i] = content[i];
            }
            //Присваиваем индексу вставляемый элемент
            newArray[index] = item;
            //Дописываем остальную часть массива в новый массив
            int startIndex = index + 1;
            for (int i = startIndex; i < newArray.length; i++) {
                newArray[i] = tempArray[i - startIndex];
            }
            //Присваиваем значение нового массива content
            this.content = newArray;
            //Присваиваем length новое значение длины массива
            this.length = content.length;
        } else {
            throw new ArrayIndexOutOfBoundsException("Incorrect index");
        }


    }


    //Возвращаем ссылку на новый массив, копируем значение из content
    public Object[] toArray() {
        Object[] array = new Object[length];
        for (int i = 0; i < length; i++) {
            array[i] = this.content[i];
        }
        return array;
    }

    public int getLength() {
        return this.length;
    }


    @Override
    public String toString() {
        return Arrays.toString(content);
    }

    private void checkAddedItemNull(Object item) {
        if (item == null) {
            throw new IllegalArgumentException("Added item can't be null");
        }
    }
}



