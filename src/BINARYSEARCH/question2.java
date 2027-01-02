package BINARYSEARCH;

public class question2 {
    static void main() {
        int arr[]={87,65,55,34,22,13,10,9,1};
        System.out.println(binarysearch2(arr,22));

    }
     public static int binarysearch2(int arr[],int target){
        int s=0;
        int e= arr.length-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if(arr[m]==target){
                return m;
            }
            else if(arr[m]<target){
                e=m-1;
            }
            else{
                s=m+1;
            }
        }
        return -1;
    }
}
