package linkedList;

import exceptions.EmptyListException;

public class DoublyLinkedList<E extends Comparable<E>> implements Liste<E>{

    private Node<E> head , tail;
    private int currentSize;

    public DoublyLinkedList () {
        head = tail = null;
        currentSize = 0;
    }

    private static class Node<E> {
        private Node<E> next , prev;
        private E data;

        public Node (E object) {
            next = prev = null;
            data = object;
        }
    }

    @Override
    public void addFirst(E obj) {
        Node<E> node = new Node(obj);
        if (head == null) {
            head = tail = node;
        }else {
            node.next = head;
            head.prev = node;
            head =node;
        }
        currentSize++;
    }

    @Override
    public void addLast(E obj) {
        Node<E> node = new Node(obj);
        if (head == null) head = tail =node;
        else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
        currentSize++;
    }

    @Override
    public E removeFirst() throws EmptyListException {
        if (head == null) throw new EmptyListException();
        E data = head.data;
        if (head == tail) {
            head = tail = null;
        }else {
            head.next.prev = null;
            head = head.next;
        }
        currentSize--;
        return data;
    }

    @Override
    public E removeLast() throws EmptyListException {
        if (head == null) throw new EmptyListException();
        E data = tail.data;
        if (head == tail) return removeFirst();
        tail.prev.next = null;
        tail = tail.prev;
        currentSize --;
        return data;
    }

    @Override
    public E remove(E object) throws EmptyListException {

        return null;
    }

    @Override
    public boolean contains(E object) {
        return false;
    }
}
