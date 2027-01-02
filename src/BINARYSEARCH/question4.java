package BINARYSEARCH;

public class question4 {
    static void main() {
        int arr[]={2,4,7,10,12,16,19,23,26,29,40,45};
        System.out.println( binarysearchh(arr,34));
    }
    public static int binarysearchh(int arr[],int target){
        int s=0;
        int e=arr.length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                s=mid+1;
            }
            else {
                e=mid-1;
            }
        }
        return -1;
    }
}
