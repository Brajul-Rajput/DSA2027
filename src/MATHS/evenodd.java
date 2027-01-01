package MATHS;

import java.util.Scanner;

public class evenodd {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number  : ");
        int nums= sc.nextInt();
        if(nums%2==0){
            System.out.println(" number is even "+nums);
        }
        else{
            System.out.println(" number is odd "+nums);
        }
    }
}
