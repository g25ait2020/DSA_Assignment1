import java.util.TreeSet;

public class KUniqueArray {
    public static void main(String[] args) {
        int arr[] = {2,3,6,7,8,1,2,7,6};
        int k = 7;
        System.out.println(IsUniqueBST(arr,k));
    }
    public static boolean IsUniqueBST(int arr[], int k){
        TreeSet<Integer> bst = new TreeSet<>();

        for (int i = 0; i < arr.length; i++) {

            // If element already exists in BST → duplicate within k distance
            if (bst.contains(arr[i])) {
                return false;
            }

            bst.add(arr[i]);

            // Maintain window size of at most k elements
            if (i >= k) {
                bst.remove(arr[i - k]);
            }
        }

        return true;
    }
}
