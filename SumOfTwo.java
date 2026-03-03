import javafx.scene.effect.SepiaTone;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SumOfTwo {

    public static void main(String[] args) {
        // Inputs set s ; sum ; Sample input taken randomly
        Set<Integer> s = new HashSet<Integer>();
        s.add(3);
        s.add(1);
        s.add(5);
        s.add(7);
        s.add(10);
        s.add(4);// {3,1,5,7,10,4};
        int sum = 12;
        if(twoSumBinarySearch(s,sum))
            System.out.println("Elements with sum as target exist");
        else
            System.out.println("Elements with sum as target do not exist");
    }

        public static boolean twoSumBinarySearch(Set<Integer> s,int sum){
            int k=0;
            int len = s.size();
            int arr[] =new int[len];
            for(int i:s){
                arr[k]= i;
                k++;
            }
            //Converting set to array
            Arrays.sort(arr);
            for(int i=0 ; i < len-1 ;i++){
                if( binarySearch(arr,i+1,len-1,sum-arr[i])) {
                    return true;
                }
            }
            return false;
        }


   static boolean binarySearch(int a[],int left,int right,int target){
        while(left<= right){
            int mid = left +( right - left )/2;
            if (a[mid] == target)
                return true;
            else if(a[mid]<target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }

        }
        return false;
    }
}
