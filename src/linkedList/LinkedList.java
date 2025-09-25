    package linkedList;

    import exceptions.EmptyListException;

    public class LinkedList<E extends Comparable> implements Liste<E> {

        private Node<E> head;
        private Node<E> tail;
        private int currentSize;

        public LinkedList() {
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
                head = tail =node;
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
            tail =node;
            currentSize ++;
        }

        @Override
        public E removeFirst() {
            if (head == null) throw new EmptyListException();
            E data = head.data;
            if (head == tail) {
                head = tail = null;
            }else {
                head = head.next;
            }
            currentSize--;
            return data;
        }

        @Override
        public E removeLast() throws EmptyListException {
            Node<E> current = head , prev =null;
            if (head == null) throw  new EmptyListException();
            if (head == tail) return removeFirst();
            while (current != tail) {
                prev =current;
                current = current.next;
            }
            tail = prev;
            prev.next =null;
            currentSize --;
            return current.data;
        }

        @Override
        public E remove(E object) throws EmptyListException {
            Node<E> current = head , prev = null;
            while (current != null) {
                if (this.contains(object)) {
                    if (current == head) {
                       return removeFirst();
                    }
                    if (current == tail ) {
                       return removeLast();
                    }
                    prev.next = current.next;
                    currentSize--;
                    return current.data;
                }
                prev = current;
                current = current.next;
            }
            return null;
        }

        @Override
        public boolean contains(E object) {
            Node<E> current = head;
            if (object.compareTo(current.data) == 0) return true;
            return false;
        }


    }
