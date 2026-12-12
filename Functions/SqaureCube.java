package Functions;
import java.util.*;

public class SqaureCube { 
    public static int square(int num){
        num = num *num;
        return num;
    }
    public static int cube(int num){
        num = num * num * num;
        return num;
    }

    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        int square = square(num);
        int cube = cube(num);

        System.out.println("Square of " + num + " is " + square);
        System.out.println("Cube of " + num + " is " + cube);
    }
}
