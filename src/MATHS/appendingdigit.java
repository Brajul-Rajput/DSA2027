package MATHS;
import java.util.*;
public class appendingdigit {
    static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the number is : ");
        int nums=sc.nextInt();
        boolean isneg=false;
        if(nums<0){
            isneg=true;
            nums=nums*-1;
        }

        System.out.println("enter the append digitb 0-9 : ");
        int digit=sc.nextInt();
        int sum=nums*10+digit;
        if(isneg){
            sum=sum*-1;
        }
        System.out.println("The nums is "+nums + " append is "+digit+" -> "+sum );
    }
}
