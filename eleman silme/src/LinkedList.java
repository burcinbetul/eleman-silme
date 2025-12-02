public class LinkedList {
    private Node head;
    private Node tail;

    public LinkedList(){
        head = null;
        tail = null;
    }
    public void add(int data){
        Node newNode  = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
    }
    public int removeTheHead(){
        Node temp = head;
        if(head == null){
            throw new IllegalStateException("The list is empty");
        }
        else if(head.next == null){
            head = null;
            tail = null;
        }
        else{
            head = head.next;
        }
        return temp.data;
    }
    public void removeTheTail(){
        if(head == null){
            throw new IllegalStateException("The list is empty");
        }
        else if(head.next == null){
            head = null;
            tail = null;
        }
        else{
           Node temp = head;
           Node temp2 = head;
           while (temp.next != null){
               temp2 = temp;
               temp = temp.next;
           }
           temp2.next = null;
           tail = temp2;
        }
    }

    public void print(){
        if(head == null){
           System.out.println("The list is empty");
           return;
        }
        Node temp = head;
        System.out.print("head->");
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("tail");
    }
}
