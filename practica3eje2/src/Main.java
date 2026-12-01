import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantós números quieres?: ");
        int cantidad = sc.nextInt();
        int numEntero[] = new int[cantidad];
        int suma = 0;
        for (int i = 0; i < numEntero.length; i++){
                    numEntero[i] =  (int) (Math.random() *10);

            System.out.println("Número: "+ numEntero[i]);

            suma = suma + numEntero[i];
        }
        System.out.println("La suma final es: " + suma);

        sc.close();
    }
}
