package STRIVER_DSA;


/* Pattern 1


        *****
        *****
        *****
        *****
        *****

 */

import java.util.Scanner;

public class pattern1 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the n ");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
