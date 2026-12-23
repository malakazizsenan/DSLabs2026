package CircualrLinkedList;

import java.security.PublicKey;

public class CircularLinkedList<E> {
    private Node<E> tail;
    private int size;

    public CircularLinkedList() {
        tail=null;
        size=0;
    }

  public int size(){
        return size;
  }
  public boolean isEmpty(){
        return size()==0;
  }
  public void addFirst(E data){
        if (isEmpty()){
            Node<E> newNode= new Node<>(data,null);
            tail=newNode;
            newNode.setNext(tail);
        }
        else {
            Node<E> newNode = new Node<>(data, tail.getNext());
            tail.setNext(newNode);
        }
        size++;
  }

  public void addLast(E data){
        addFirst(data);
        tail=tail.getNext();
  }
  public E getFirst(){
        if(isEmpty())return null;
        return tail.getNext().getData();
  }
    public E getLast() {
        if (isEmpty()) return null;
        return tail.getData();
    }
  public E removeFirst(){
        if (isEmpty()) return null;
        E delete=tail.getNext().getData();
        if (tail==tail.getNext())tail=null;
        else {
            tail.setNext(tail.getNext().getNext());
        }
    size--;
        return delete;

  }
  public void rotate(){
        if(tail!=null)
            tail=tail.getNext();
  }
  public E removeLast(){
        if (isEmpty())return null;
        E deleted= tail.getData();
        if (tail==tail.getNext())
            tail=null;
        else{
            Node<E> temp=tail.getNext();
            while (temp.getNext()!=tail){
                temp=temp.getNext();}

            tail.setNext(tail.getNext().getNext());
            tail=temp;
            }
        size--;
        return deleted;
        }
  public void display() {
        if (isEmpty())return;
        Node<E> temp=tail.getNext();
        do{
            System.out.println(temp.getData());
            temp=temp.getNext();
        } while (temp!=tail.getNext());
      System.out.println("Go first"+temp.getData());
  }


    class Node<E>{

        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {

            if(isEmpty())
                return null;
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            if(isEmpty())
                return null;
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }

}
