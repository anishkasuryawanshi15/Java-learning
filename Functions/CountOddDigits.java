package Functions;
import java.util.*;
public class CountOddDigits{
    public static int countOdd(int num) {
        int count = 0;
        while (num > 0) {
            int digit = num % 10;
            if (digit % 2 != 0) {
                count++;
            }
            num = num / 10;
        }
        return count;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Number of Odd Digits: " + countOdd(num));
        sc.close();
    }
}