package MATHS;

import java.util.Scanner;

public class reversenumber {
    static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the number  : ");
        int nums=sc.nextInt();
        int sum=0;
       boolean neg=false;
        if(nums==0){
            System.out.println("0");
       }
        if(nums<0){
           neg=true;
            nums=-1*nums;
        }
            while(nums>0){
                int rem=nums%10;
                sum=sum*10+rem;
                nums/=10;
            }
        if(neg){
            sum=sum*-1;
       }
            System.out.println(sum);
    }
}
