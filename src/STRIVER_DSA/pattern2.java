package STRIVER_DSA;


import java.util.Scanner;

/*


        *

        **

        ***

        ****

        *****

 */
public class pattern2 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the n ");
        int n= sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
