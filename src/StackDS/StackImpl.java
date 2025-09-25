package StackDS;

public class StackImpl<E> implements StackI<E>{

    private int maxSize;
    private E[] stackArray;
    private int top;

    public StackImpl (int size) {
        this.maxSize = size;
        this.stackArray = (E[]) new Object[maxSize];
        top = -1;
    }

    @Override
    public void push(E element) {
        if (isFull()) {
            throw new RuntimeException("Stack overflow");
        }
        stackArray[++top] = element;
    }

    @Override
    public E pop() throws RuntimeException {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        E poppedElement = stackArray[top];
        stackArray[top] = null;
        top --;
        return poppedElement;
    }

    @Override
    public E peek() throws RuntimeException {
        if (isEmpty()) {
            throw  new RuntimeException("Stack underflow");
        }
        return stackArray[top];
    }


    @Override
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    @Override
    public boolean isEmpty() {
        return (top == -1);
    }

}
