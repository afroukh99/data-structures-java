package linkedList;


import exceptions.EmptyListException;

public class LinkedList<E> implements Liste<E> {

    private Node<E> head;
    private Node<E> tail;
    private int currentSize;

    public LinkedList () {
        head = tail = null;
        currentSize = 0;
    }

    class Node<E> {
        E data;
        Node<E> next;

        public Node (E object) {
            data = object;
            next =null;
        }
    }

    @Override
    public void addFirst(E obj) {
        Node<E> node = new Node<E>(obj);
        if (head == null) {
            head = tail = node;
            currentSize++;
            return;
        }
        node.next = head;
        head = node;
        currentSize++;
    }

    @Override
    public void addLast(E obj) {
        Node<E> node = new Node<E>(obj);
        if (head == null) {
            head = tail = node;
            currentSize ++;
            return;
        }
        tail.next  = node;
        tail = node;
        currentSize ++;
    }

    @Override
    public E removeFirst() {
        if (head == null) throw  new EmptyListException();
        E data = head.data;
        if (head == tail) {
            head = tail = null;
        }else {
            head = head.next;
        }
        currentSize--;
        return data;
    }


}
