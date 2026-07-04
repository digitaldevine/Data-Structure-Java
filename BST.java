class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BST {

    Node root;
    Node temp;

    public void display() {
        if (temp == null) {
            System.out.println("Binary tree is empty");
            return;
        }
        if (temp != null) {
            System.out.println(temp.data + "->");
        }
    }

    void inorder(Node node) {
        if (node != null) {
            System.out.println(node.data);
            inorder(node.left);
            inorder(node.right);
        }
    }

    void preorder(Node node) {
        if (node != null) {
            preorder(node.left);
            System.out.println(node.data);
            preorder(node.right);
        }
    }

    void postorder(Node node) {
        if (node != null) {
            postorder(node.left);

            postorder(node.right);
            System.out.println(node.data);
        }
    }

    public static void main(String[] args) {
        BST bt = new BST();
        bt.root=new Node(30);
        bt.root.left=new Node(20);
        bt.root.left.left=new Node(10);
        bt.root.right=new Node(40);
        bt.root.right.right=new Node(50);
        bt.inorder(bt.root);

    }
}