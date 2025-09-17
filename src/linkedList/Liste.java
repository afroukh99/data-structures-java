package linkedList;

import exceptions.EmptyListException;

public interface Liste<E> {
    void addFirst (E obj);
    void addLast (E obj);
    E removeFirst () throws EmptyListException;
    E removeLast () throws EmptyListException;
}
