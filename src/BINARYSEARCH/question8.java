package BINARYSEARCH;

public class question8 {
    static void main() {
        // count
        int nums[]={5,7,7,7,8,8,10};
      int a=  firsr(nums,7,true);
       int b= last(nums,7,false);
        System.out.println((b-a)+1);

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

