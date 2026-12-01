import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String cadena = "";
        char[] letra = new char[26];
        int posicion;
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < letra.length; i++) {
            letra[i] = (char) ('A' + i);
        }
        do {
            System.out.println("Escribe un número, -1 para cerrar: ");
            posicion = sc.nextInt();
            if (posicion >= 0 && posicion < letra.length) {
                cadena = cadena + letra[posicion];
            } else if (posicion!=-1){
                System.out.println("Error, inserte otro número");
            }
        } while (posicion != -1);
        System.out.println("Cadena resultante: " + cadena);
    }
}

