package DoublyLinkedList;

public class DoublyLinkedList <E>{
private Node<E> header;
private Node<E> trailer;
private int size=0;

    public DoublyLinkedList() {
        header=new Node<E>(null,null,null);
        trailer=new Node<E>(header,null,null);
        header.setNext(trailer);
    }

    public int size(){return size;
    }
    public boolean isEmpty(){return size()==0;}
    public E getFirst() {
        if (isEmpty())
            return null;
        return header.getNext().getData();
    }
    public E getLast() {
        if (isEmpty())
            return null;

        return trailer.getPrev().getData();
    }

    class Node<E>{
        Node<E> prev;
        private E data;
        Node<E> next;

        public Node(Node<E> prev, Node<E> next, E data) {
            this.prev = prev;
            this.next = next;
            this.data = data;
        }

        public void setPrev(Node<E> prev) {
            this.prev = prev;
        }

        public void setData(E data) {
            this.data = data;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }

        public Node<E> getPrev() {
            return prev;
        }

        public Node<E> getNext() {
            return next;
        }

        public E getData() {
            return data;
        }
    }

}
