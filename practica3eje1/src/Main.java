
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double[] numReal = new double[10];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < numReal.length; i++) {
            System.out.println("Escribe un número real: ");
            numReal[i] = sc.nextDouble();
        }
        double maximo = numReal[0];
        double minimo = numReal[0];
        for (int i = 0; i < numReal.length; i++) {
            if (numReal[i] > maximo) {
                maximo = numReal[i];
            }
            if (numReal[i] < minimo) {
                minimo = numReal[i];
            }
        }
            System.out.println("El máximo es: " + maximo);
            System.out.println("El minimo es: " + minimo);

            sc.close();
        }
    }