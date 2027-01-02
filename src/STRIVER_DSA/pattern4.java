package STRIVER_DSA;

import java.util.Scanner;

/*
        1

        22

        333

        4444

        55555

 */
public class pattern4 {
    static void main() {


        Scanner sc = new Scanner(System.in);
        System.out.println("enter the n ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
