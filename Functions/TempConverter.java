package Functions;
import java.util.*;
public class TempConverter {
    public static double convertToFahrenheit(double celsius) {
        double fahrenheit = (celsius * 9 / 5) + 32;
        return fahrenheit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double result = convertToFahrenheit(celsius);

        System.out.println("Temperature in Fahrenheit: " + result);
        sc.close();
    }
}