
import java.util.*;
public class digitcounts {}
    static void main() {
Scanner sc=new Scanner (System.in);
        System.out.println("enter the nums : ");
int nums=sc.nextInt();
       if(nums<0){
           nums=nums*-1;
       }
        if(nums==0){
            System.out.println(1);
        }else {

//      divisior method
      int count = 0;
        while (nums > 0) {
            nums /= 10;
            count++;
        }
        System.out.println(count);


            // log method
//            int digit = (int) Math.log10(nums) + 1;
//            System.out.println(digit);
        }
}
