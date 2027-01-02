package STRIVER_DSA;

import java.util.Scanner;

/*
12345

1234

123

12

1
 */
public class pattern6 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the n : ");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
