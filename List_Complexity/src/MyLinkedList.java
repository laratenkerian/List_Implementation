public class MyLinkedList<E> implements List<E> {

    class Node {
        E data;
        Node next;
        Node prev;

        public Node(E data) {
            this.data = data;
        }

    }

    Node head;
    Node tail;
    int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;

    }

    public boolean add(E e) {
        Node n = new Node(e);
        if (head == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        size++;
        return true;
    }

    public void add(int index,E e) {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        Node n = new Node(e);

        if(index==0){
            if(head==null){
                head = n;
                tail = n;
            }else{
                n.next = head;
                head.prev = n;
                head = n;
            }


        }else if (index == size) {
            tail.next=n;
            n.prev=tail;
            tail= n;
        }else {
            Node pointer = head;
            for (int i = 0; i < index; i++) {
                pointer = pointer.next;
            }
            n.prev = pointer.prev;
            n.next = pointer;
            pointer.prev.next = n;
            pointer.prev = n;
        }
    size++;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
    public E remove(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        E data;
        if(size==0){
            return null;
        }
        if (index == 0) {
            if (head == null) throw new IllegalStateException("Head is null ");
            data = head.data;
            head = head.next;
            if(head!=null) head.prev=null;
            else tail = null;
        }else if (index == size-1) {
            data = tail.data;
            tail = tail.prev;
            if (tail != null){
                tail.next = null;
            }
            else head = null;
        }else{
            Node pointer = head;
            for(int i =0;i<index;i++) {
                pointer = pointer.next;
            }
            data = pointer.data;
            pointer.prev.next=pointer.next;
            pointer.next.prev=pointer.prev;
            pointer.prev=null;
            pointer.next=null;

        }
        size--;
        return data;
    }

    private int searchFirstOccurence(Object o) {
        Node pointer = head;
        int index = 0;
        while (pointer != null) {
            if (o == null ? pointer.data == null : o.equals(pointer.data)) {
                return index;
            }
            pointer = pointer.next;
            index++;
        }
        return -1;
    }
    @Override
    public boolean remove(Object o) {
        int index = searchFirstOccurence(o);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }

    public int size() {
        return size;
    }

    public String toString() {
        String s="";
        Node pointer = head;
        while (pointer != null) {
            s+=pointer.data+" ";
            pointer = pointer.next;
        }
        return s;
    }

}
