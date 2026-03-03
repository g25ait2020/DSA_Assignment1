public class MinDiffBST {
    static Integer prev = null;
    static int minDiff = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Node tree = new Node(5);
        tree.left =new Node(3);
        tree.left.left = new Node(1);
        tree.right = new Node(8);
        tree.right.left = new Node(6);
        tree.right.right = new Node(10);
        System.out.println(getMinimumDifference(tree));
    }

        public static int getMinimumDifference(Node root) {
            inorder(root);
            return minDiff;
        }
    public static void inorder(Node node) {
        if(node == null) return;

        inorder(node.left);

        if(prev != null) {
            minDiff = Math.min(minDiff, node.key - prev);
        }
        prev = node.key;

        inorder(node.right);
    }

    }

