package CircualrLinkedList;

public class Main {

    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addFirst(30);
        clist.addFirst(40);
        clist.removeFirst();
        System.out.println(clist.getFirst());
        clist.rotate();
        System.out.println(clist.getFirst());
        clist.display();
    }
}
