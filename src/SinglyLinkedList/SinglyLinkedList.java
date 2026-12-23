package SinglyLinkedList;

public class SinglyLinkedList<E> {
    private Node<E> head=null;
    private Node<E> tail=null;
    private int size=0;


    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size()==0;
    }
    public void addFirst(E data) {
        Node<E> newNode = new Node<>(data, head);

        if (isEmpty())
            tail = newNode;

        head = newNode;
        size++;
    }
    public E getFirst(){
        if(isEmpty())
            return null;
        return head.getData();
    }
    public E getLast(){
        if(isEmpty())
            return null;
        return tail.getData();
    }

    public E removeFirst(){
        if (isEmpty())return null;
        E deleted= head.getData();
        head=head.getNext();
        size--;
        if (isEmpty())
            tail=head;
        return deleted;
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

    public void display(){
        Node<E> temp=head;
        while (temp!= null){
            System.out.print(temp.getData()+"--->");
            temp=temp.getNext();
        }
        System.out.println("null");
    }
public void addLast(E data){
        Node<E> newNode=new Node<E>(data,null);
        if (isEmpty()){
            head=newNode;
        }
        else {
            tail.setNext(newNode);
        }
        tail=newNode;
        size++;
}
public E removeLast(){
        if (isEmpty()) return null;
        E deleted=tail.getData();
         if (head==tail){
             head=null;
             tail=null;
         }
         else {
             Node<E> temp=head;
             while (temp.getNext()!=tail){
                 temp=temp.getNext();
             }
             temp.setNext(null);
             tail=temp;
         }
         size--;
        return deleted;
}


}
