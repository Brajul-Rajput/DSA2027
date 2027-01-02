package BINARYSEARCH;

public class question7 {
    static void main() {
        // leetcode 34. Find First and Last Position of Element in Sorted Array
        int nums[]={5,7,7,7,8,8,10};
        System.out.println(firsr(nums,7,true));
       System.out.println(last(nums,7,false));

    }

    public static int firsr(int arr[],int target ,boolean isfirst){
        int s=0;
        int e=arr.length-1;
        int ans =-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if(arr[m]==target){
                ans =m;
                if(isfirst){
                    e=m-1;
                }
                else{
                    s=m+1;
                }
            }
            else if(arr[m]<target){
                s=m+1;
            }
            else{
                e=m-1;
            }
        }
        return ans;
    }
    public static int last(int arr[],int target ,boolean islast){
        int s=0;
        int e=arr.length-1;
        int ans =-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if(arr[m]==target){
                ans =m;
                if(islast){
                    e=m-1;

                }
                else{
                    s=m+1;

                }
            }
            else if(arr[m]<target){
                s=m+1;
            }
            else{
                e=m-1;
            }
        }
        return ans;
    }
}
