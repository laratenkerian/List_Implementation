import java.util.Arrays;

public class MyArrayList<E>implements List<E> {

    private Object[] array;// array.length is my capacity
    private int size;// size is how many elements I have

    //Contructor
    public MyArrayList() {
        array = new Object[10];
        size = 0;
    }

    public boolean add(E e) {
        if (size == array.length) {
            array = Arrays.copyOf(array, array.length * 2);
        }
        array[size] = e;
        size++;
        return true;
    }

    public void add(int index, E e) {
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        if (size == array.length) {
            array = Arrays.copyOf(array, array.length * 2);
        }
        for(int i = size; i > index; i--) {
            array[i] = array[i-1];
        }
        array[index] = e;
        size++;
    }

    public void clear() {
        array= new Object[10];
        size = 0;
    }

    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        E value = (E) array[index];
        array[index] = null;
        for (int i = index; i < size-1; i++) {
            array[i] = array[i + 1];
        }
        array[size-1] = null;
        size--;
        if (size == array.length / 4) {
            array = Arrays.copyOf(array, array.length / 2);
        }
        return value;
    }
    private int searchFirstOccurence(Object o) {
        for (int i = 0; i < size; i++) {
            if (o == null ? array[i] == null : o.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }

    public boolean remove(Object o) {
        int index = searchFirstOccurence(o);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }

    public int size(){
        return size;
    }

    public String toString() {
        String s = "";
        for(int i = 0; i < size; i++) {
            s+=i+": "+array[i] + " ";
        }
        return s;
    }

}
