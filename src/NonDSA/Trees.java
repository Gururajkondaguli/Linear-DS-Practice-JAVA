package NonDSA;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        
        this.left=null;
        this.right=null;
    }
}

public class Trees {
    Node root;

    public static void main(String[] args) {
        // Create an instance of Trees class
        Trees tree = new Trees();

        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);
        tree.root.left.right.left = new Node(6);
        tree.root.left.right.right = new Node(7);

         

        
        
        // Print tree using in-order traversal
        System.out.print("In-order Traversal: ");
        tree.inorder(tree.root);
    }

    // In-order traversal (Left, Root, Right)
    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }
}
