package Functions;
import java.util.*;
public class SumOfNum {

    public static int calculateSum(int number) {
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }
        return sum;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int result = calculateSum(number);

        System.out.println("Sum of digits = " + result);

        sc.close();
    }
}