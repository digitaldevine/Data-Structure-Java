class Node {

    int data;
    Node next, prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class DoublyLinkedlist {

    Node head;

    void addNode(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        }

        else {

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.prev = temp;
        }
    }

    void deleteNode() {

        if (head == null) {
            System.out.println("List is empty");
        }

        else {

            head = head.next;

            if (head != null) {
                head.prev = null;
            }
        }
    }

    void display() {

        Node temp = head;

        if (temp == null) {
            System.out.println("List is empty");
        }

        else {

            while (temp != null) {
                System.out.print(temp.data + " <-> ");
                temp = temp.next;
            }

            System.out.println("null");
        }
    }

    public static void main(String[] args) {

        DoublyLinkedlist link = new DoublyLinkedlist();

        link.addNode(10);
        link.addNode(20);
        link.addNode(30);

        link.display();

        link.deleteNode();

        link.display();
    }
}