package BINARYSEARCH;

public class question5 {
    static void main() {
        int arr[]={2,2,4,4,4,5,6,7,9,10};
        System.out.println(firsroccurance(arr,4 ,true));

    }
    public static int firsroccurance(int arr[],int target ,boolean isfirst){
        int start = 0 ;
        int ans =-1;
        int end = arr.length-1 ;
        while(start <= end )
        {


         int mid = start + ( end - start ) / 2 ;
         if(arr[mid]==target){
             ans =mid;
             if(isfirst){
                 end=mid-1;
             }
             else{
                 start=mid+1;
             }
         }
         else if(arr[mid]<target){
             start=mid+1;
         }
         else{
             end=mid-1;
         }
        }
        return ans;
    }
}
