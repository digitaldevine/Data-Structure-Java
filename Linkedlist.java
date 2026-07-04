class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Linkedlist {
    Node head;
    

    void addnode(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;

        } else {
            newnode.next = head;
            head = newnode;
        }

    }

    void display() {
        Node temp = head;
        if (temp == null) {
            System.out.println("list is empty");
        } else {
            while (temp != null) {
                System.out.println(temp.data + "->");
                temp = temp.next;

            }
            System.out.println("Null");
        }
    }
    void deletenode(){
        if(head==null){
            System.out.println("Node is empty");
        }
        else{
            head=head.next;
        }
    }

    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addnode(10);
        ll.addnode(20);
        ll.display();
        ll.deletenode();
        ll.display();

    }

}