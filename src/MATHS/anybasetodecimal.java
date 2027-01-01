package MATHS;

import java.util.Scanner;

public class anybasetodecimal {
    static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the any base number  : ");
        int num =sc.nextInt();
        System.out.println("enter the base  : ");
        int base=sc.nextInt();
        int count=0;
        //  int digit =0;
        while(num<0) {
            int rem = num % 10;
            int digit = rem * (int)Math.pow(base, count);
            count++;
            num/=10;
            System.out.println(digit);
        }
    }
}
