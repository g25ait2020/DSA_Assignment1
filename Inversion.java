public class Inversion
{
    public static void main(String[] args) {
        //Sample input taken randomly
        int[] arr = {1, 4, 5, 7, 3, 2};
        int l = 0, r = arr.length - 1;

       System.out.println( sort(arr,l,r) );
    }

    public static int sort(int[] arr, int l ,int r){
        if (l <r) {
            int m = (l + r) / 2;
            int count_l =   sort(arr, l, m);
            int count_r =sort(arr, m + 1, r);
            int inv_count =merge(arr,l,m,r);
            return count_l + count_r + inv_count;

        }
        else
            return 0;
    }
    public static int merge(int[] arr, int l,int m ,int r){
        int inv_count =0;
        int nl = m-l+1;
        int nr = r-m;
        int L[] =new int[nl];
        int R[] = new int[nr];

        for(int i=0; i<nl;i++){
            L[i] = arr[l+i];
        }
        for(int j=0;j<nr;j++){
            R[j] = arr[m+1+j];
        }
        int i=0,j=0,k=l;
        while(i< nl && j < nr){
            if(L[i]<R[j]){
                arr[k] =L[i];
                i++;
            }
            else {
                arr[k] = R[j];
                inv_count = inv_count + nl -i;
                j++;
            }
            k++;
        }

        while(i<nl){
            arr[k] = L[i];
            i++;
            k++;
        }
        while(j<nr){
            arr[k] = R[j];
            j++;
            k++;
        }

    return inv_count;
    }
}
