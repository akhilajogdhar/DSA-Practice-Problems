public class BinaryTree {

    static class Node{
        int key;
        Node left, right;

        Node(int val){
            key =val;
            left =right=null;
        }
    }

    static Node root;

    boolean isSymmetric(){
       return isMirror(root, root);
    }

    boolean isMirror(Node t1, Node t2){
        if(t1 == null && t2 == null)
            return true;

        if( t1 != null && t2 != null && t1.key == t2.key)
            return (isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left));

        return false;
    }

    int maxDepth(Node node){
        if (node == null)
            return 0;
        else{
            int lheight = maxDepth(node.left);
            int rheight = maxDepth(node.right);
            if(lheight > rheight){
                lheight = lheight+1;
                return lheight;
            }else{
                rheight+= 1;
                return rheight;
            }
        }
    }

    private int countNodes(Node node){
        int count =1;
        if(node.right !=null)
            count= count+countNodes(node.right);
        if(node.right != null)
            count = count+countNodes(node.right);

        return count;
    }

    // Driver code
    public static void main(String args[])
    {
        BinaryTree tree = new BinaryTree();
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(2);
        tree.root.left.left = new Node(3);
        tree.root.left.right = new Node(4);
        tree.root.right.left = new Node(4);
        tree.root.right.right = new Node(3);
        int count = tree.countNodes(root);
        System.out.println(count);
        boolean output = tree.isSymmetric();
        if (output == true)
            System.out.println("Symmetric");
        else
            System.out.println("Not symmetric");
    }
}
