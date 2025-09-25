package linkedlist;

import exceptions.EmptyListException;

public interface Liste<E> {
    void addFirst (E obj);
    void addLast (E obj);
    E removeFirst () throws EmptyListException;
    E removeLast () throws EmptyListException;
    E remove (E object) throws EmptyListException;
    boolean contains (E object);
}
