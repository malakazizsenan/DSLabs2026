package SinglyLinkedList;

public class Main {

    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("Malak");
        slist.addFirst("Narmeen");
        slist.addFirst("Tasneem");
        slist.addFirst("Zinab");
        slist.addFirst("Raghad");
        slist.removeFirst();
        slist.removeFirst();
        slist.display();
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());

    }
}

