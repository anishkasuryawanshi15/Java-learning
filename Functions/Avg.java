package Functions;
import java.util.*;
public class Avg {
    public static double average(int a, int b, int c) {
        return (a + b + c) / 3;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        double avg = average(a, b, c);
        System.out.println("Average of " + a + ", " + b + ", and " + c + " is: " + avg);
        sc.close();
    }
}
