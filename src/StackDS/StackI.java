package StackDS;

public interface StackI<E> {
    void push (E element) throws RuntimeException;
    E pop () throws RuntimeException;
    E peek () throws RuntimeException;
    boolean isFull();
    boolean isEmpty();
}
