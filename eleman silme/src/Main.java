//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(2);
        ll.add(3);
        ll.add(4);
        ll.add(5);
        ll.add(6);
        ll.add(7);
        ll.add(8);
        ll.print();
        System.out.println("REMOVE THE HEAD:");
        ll.removeTheHead();
        ll.print();
        System.out.println("REMOVE THE TAİL");
        ll.removeTheTail();
        ll.print();
        ll.removeTheTail();
        ll.print();
        ll.removeTheTail();
        ll.print();
        ll.removeTheTail();
        ll.print();
        ll.removeTheTail();
        ll.print();
        ll.removeTheTail();
        ll.print();

    }
}
/* head->2->3->4->5->6->7->8->tail
REMOVE THE HEAD:
head->3->4->5->6->7->8->tail
REMOVE THE TAİL
head->3->4->5->6->7->tail
head->3->4->5->6->tail
head->3->4->5->tail
head->3->4->tail
head->3->tail
The list is empty */