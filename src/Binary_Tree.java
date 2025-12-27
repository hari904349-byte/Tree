import java.util.Scanner;

public class Binary_Tree {

    Binary_Tree(){}

    private static class Node{
        int value;
        Node left;
        Node right;

        Node(int value){
            this.value=value;
        }
    }

    private static Node root;

    public static void insert(int val) {
        if (root == null) {
            root = new Node(val);
            return;
        }
        insert(root, val);
    }

    public static void insert(Node node, int val) {

        // Go to left subtree
        if (val < node.value) {
            if (node.left == null) {
                node.left = new Node(val);
                return;
            }
            insert(node.left, val);
        }

        // Go to right subtree
        else if (val > node.value) {
            if (node.right == null) {
                node.right = new Node(val);
                return;
            }
            insert(node.right, val);
        }

        // If value already exists → do nothing (optional)
    }


    public static void populate(Scanner scanner){
        System.out.println("Enter the root Node :");
        int val=scanner.nextInt();
        root=new Node(val);
        populate(scanner, root);
    }
    public static void populate(Scanner scanner, Node node){
        System.out.println("Do you want to enter Left of"+node.value);
        boolean left=scanner.nextBoolean();
        if(left){
            int value=scanner.nextInt();
            node.left=new Node(value);
            populate(scanner, node.left);
        }
        System.out.println("Do you want to enter right of"+node.value);
        boolean right=scanner.nextBoolean();
        if(right){
            int value=scanner.nextInt();
            node.right=new Node(value);
            populate(scanner, node.right);
        }

    }

    public static void display(){
        display(root, "");
    }
    public static void display(Node node, String indent){
        if(node==null){
            return ;
        }
        System.out.println(node.value);
        display(node.left,indent+"\t");
        display(node.right, indent+"\t");
    }

    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        insert(10);
        insert(20);
        insert(5);
        insert(7);


//        populate(obj);
       display();
    }
}
