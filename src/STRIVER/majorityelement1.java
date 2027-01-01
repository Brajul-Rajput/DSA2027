package STRIVER;

public class majorityelement1 {
    static void main() {
        int arr[] = {7, 0, 0, 1, 7, 7, 2, 7, 7};

      int count=0;
        int ele=0;
        for(int i=0;i< arr.length;i++){
            if(count==0){
              //  count=1;
                ele=arr[i];
            }
             if(arr[i]==ele){
                count++;
            }else{
                 count--;
             }
        }
        System.out.println(ele);
    }
}
/*


                int count = 0;
                int candidate = 0;

                for (int i = 0; i < nums.length; i++) {

                    if (count == 0) {
                        candidate = nums[i];
                    }

                    if (nums[i] == candidate) {
                        count++;
                    } else {
                        count--;
                    }
                }
        System.out.println(count);
            }
        }
*/