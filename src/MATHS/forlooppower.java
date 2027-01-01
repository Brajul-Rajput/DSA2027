package MATHS;

import java.util.Scanner;

public class forlooppower {
    static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the number  : ");
        int a=sc.nextInt();
        System.out.println("enter the power : ");
        int b=sc.nextInt();
        int res=1;
        for(int i=1;i<=b;i++){
            res=res*a;
        }
        System.out.println(res);
    }
}
