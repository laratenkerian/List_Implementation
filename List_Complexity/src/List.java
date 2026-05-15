public interface List<E> {
    boolean add(E e);

    void add(int index,E element);

    void clear();

    E remove(int index);

    boolean remove(Object o);

    int size();

    String toString();

}
