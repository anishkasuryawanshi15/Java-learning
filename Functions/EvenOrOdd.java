package Functions;
import java.util.*;
public class EvenOrOdd {

    public static String checkEvenOdd(int number) {

        if (number % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        String result = checkEvenOdd(number);

        System.out.println(number + " is an " + result + " Number");

        sc.close();
    }
}