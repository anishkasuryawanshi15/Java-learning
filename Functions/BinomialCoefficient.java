package Functions;
import java.util.*;
public class BinomialCoefficient{

    public static int factorial(int n){
        int fact = 1;
        for (int i=1; i<=n; i++){
            fact =  fact * i;
        }
        return fact;
    }
    public static int binCoeff(int n, int r){
        int nFact = factorial(n);
        int rFact = factorial(r);
        int nmrFact = factorial(n-r);

        return nFact/(rFact*nmrFact);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter r: ");
        int r = sc.nextInt();

        System.out.println("Binomial Coefficient = " + binCoeff(n,r));

        sc.close();
    }
}