package MATHS;

import java.util.Scanner;

public class insertfront {
    static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the nums : ");
        int nums=sc.nextInt();
        System.out.println("insert digit front  : ");
        int digit=sc.nextInt();
       int copy=nums;
        int count=0;

        while(nums>0){
            nums/=10;
            count++;
        }
        // digit*10^count+nums
      int out= digit*(int)Math.pow(10,count)+copy;
        System.out.println(out);
    }
}
