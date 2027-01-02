package STRIVER_DSA;

import java.util.Scanner;

/*
 *****

 ****

 ***

 **

 *
 */
public class pattern5 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the n ");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=i;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
