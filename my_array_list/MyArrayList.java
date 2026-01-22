package array_list_practice.practice.my_array_list;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class MyArrayList<T> implements List<T>{
    private int size;
    private T[] data;
    private final static int BASIC_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public MyArrayList() {
        data = (T[]) new Object[BASIC_CAPACITY];
    }

    @Override
    public void addFirst(T t) {
        checkArgumentNotNull(t);
        ensureCapacity();
        System.arraycopy(data, 0, data, 1, size);
        set(0, t);
        size++;
    }

    @Override
    public void addLast(T t) {
        checkArgumentNotNull(t);
        ensureCapacity();
        data[size] = t;
        size++;

    }

    @Override
    public T getFirst() {
        return get(0);
    }

    @Override
    public T getLast() {
        return get(size - 1);
    }

    @Override
    public T removeFirst() {
        T removedItem = data[0];
        System.arraycopy(data, 1, data, 0, size);
        size--;
        return removedItem;
    }

    @Override
    public T removeLast() {
        T removedItem = get(size - 1);
        System.arraycopy(data, 0, data, 0, size - 1);
        size--;
        return removedItem;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean add(T t) {
        addLast(t);
        return true;
    }

    @Override
    public boolean contains(Object o) {
        if (indexOf(o) != -1) {
            return true;
        }
        return false;
    }

    @Override
    public int indexOf(Object o) {
        int index = -1;

        for (int i = 0; i < size; i++) {
            if (o == null ? data[i] == null : data[i].equals(o)) {
                index = i;
                break;
            }
        }
        return index;
    }

    @Override
    public boolean remove(Object o) {
        int removeIndex = indexOf(o);

        if (removeIndex != -1) {
            remove(removeIndex);
            return true;
        }

        return false;
    }


    @Override
    public T get(int index) {
        checkIndex(index);
        return data[index];
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    @Override
    public void add(int index, T element) {
        checkIndex(index);
        checkArgumentNotNull(element);
        ensureCapacity();

        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = element;
        size++;

    }

    @Override
    public T set(int index, T element) {
        checkIndex(index);
        checkArgumentNotNull(element);

        data[index] = element;

        return element;
    }

    @Override
    public T remove(int index) {
        checkIndex(index);
        T removedItem = get(index);
        if (index == 0) {
            removeFirst();
        } else {
            System.arraycopy(data, index + 1, data, index, size - index);
            size--;
        }

        return removedItem;
    }

    @Override
    public void replaceAll(UnaryOperator<T> operator) {
        List.super.replaceAll(operator);
    }

    @Override
    public void sort(Comparator<? super T> c) {
        List.super.sort(c);
    }

    @Override
    public Spliterator<T> spliterator() {
        return List.super.spliterator();
    }

    @Override
    public List<T> reversed() {
        return List.super.reversed();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T1> T1[] toArray(T1[] a) {
        return null;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        return false;
    }

    @Override
    public boolean addAll(int index, Collection<? extends T> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override
    public int lastIndexOf(Object o) {
        return 0;
    }

    @Override
    public ListIterator<T> listIterator() {
        return null;
    }

    @Override
    public ListIterator<T> listIterator(int index) {
        return null;
    }

    @Override
    public List<T> subList(int fromIndex, int toIndex) {
        return List.of();
    }

    @Override
    public <T1> T1[] toArray(IntFunction<T1[]> generator) {
        return List.super.toArray(generator);
    }

    @Override
    public boolean removeIf(Predicate<? super T> filter) {
        return List.super.removeIf(filter);
    }

    @Override
    public Stream<T> stream() {
        return List.super.stream();
    }

    @Override
    public Stream<T> parallelStream() {
        return List.super.parallelStream();
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        List.super.forEach(action);
    }

    private void ensureCapacity() {
        if (size >= data.length) {
            //Увеличиваем размер массива примерно в 1.5 раза
            int newCapacity = (int) (((int) data.length) * 1.5);
            T[] newData = (T[]) new Object[newCapacity];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
            System.out.println("Array increased!New capacity: " + data.length);
        }

    }

    private void checkArgumentNotNull(Object argument) {
        if (argument == null) {
            throw new IllegalArgumentException("Argument can't be null");
        }
    }

    private void checkIndex(int index) {
        if (index >= size || index < 0) {
            throw new ArrayIndexOutOfBoundsException("Incorrect index");
        }
    }


    @Override
    public String toString() {
        String arrayListString = "";
        if (size == 0) {
            return "[]";
        } else {
            for (int i = 0; i < size - 1; i++) {
                arrayListString += get(i) + ", ";
            }
            arrayListString += getLast();
            return "[" + arrayListString + "]";
        }
    }
}
