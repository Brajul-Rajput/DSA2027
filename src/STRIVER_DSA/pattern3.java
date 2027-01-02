package STRIVER_DSA;

import java.util.Scanner;

/*
        1

        12

        123

        1234

        12345


 */
public class pattern3 {
    static void main() {


        Scanner sc = new Scanner(System.in);
        System.out.println("enter the n ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}