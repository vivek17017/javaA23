package assignments;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class A23 {

    Scanner sc=new Scanner(System.in);
    public  void driver(){
        f1();
    }
    void f1() {
        System.out.println("Enter a size of array:");
        try {
            int n = sc.nextInt();
            if (n <= 0)
                throw new ArithmeticException("Enter a number greater than zero");



            double avg = 0;
            int[] arr = new int[n];
            System.out.println("Enter elements");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                avg = avg + arr[i];
            }
            avg = avg / n;
            System.out.println("Average is " + avg);
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage());
            f1();
        }
        catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter an integer.");

        }
    }
    void f2(){

    }

}
