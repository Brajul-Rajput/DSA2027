package BINARYSEARCH;

public class question1 {
    static void main() {
        int arr[]={2,5,8,10,15,17,19,23,27,34};
        System.out.println(binarysearch(arr,19));

    }
    public static int binarysearch(int arr[],int target){
        int s=0;
        int e= arr.length-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if(arr[m]==target){
                return m;
            }
            else if(arr[m]<target)
            {
                s=m+1;
            }
            else{
                e=m-1;
            }
        }
        return -1;
    }
}

