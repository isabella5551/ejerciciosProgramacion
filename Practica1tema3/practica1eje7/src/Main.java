import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {


        int[][] matriz = new int[4][4];

        int option;

        do {
            System.out.println("==== MENÚ ===");
            System.out.println("1. Escribir matriz");
            System.out.println("2. Sumar fila");
            System.out.println("3. Sumar columna");
            System.out.println("4. Sumar diagonal principal");
            System.out.println("5. Sumar diagonal inversa");
            System.out.println("6. Calcular media");
            System.out.println("7. Salir");

            System.out.println("Escribe que opción quieres: ");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    escribirMatriz(matriz);
                    break;
                case 2:
                    sumarFila(matriz);
                    break;
                case 3:
                    sumarColumna(matriz);
                    break;
                case 4:
                    sumarDiagonalPrincipal(matriz);
                    break;
                case 5:
                    sumarDiagonalInversa(matriz);
                    break;
                case 6:
                    calcularMedia(matriz);
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción incorrecta");
                    break;
            }
        } while (option != 7);
    }

    public static void escribirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Escribe el número que quieras en la matriz: ");
                matriz[i][j] = sc.nextInt();
            }
        }
    }

    public static void sumarFila(int[][] matriz) {
        int fila;
        int suma = 0;
        System.out.println("Qué fila quieres sumar? (del 1 al 4)");
        fila = sc.nextInt();

        if (fila >= 1 && fila <= 4) {
            fila = fila - 1;
            for (int j = 0; j < matriz[fila].length; j++) {
                suma = suma + matriz[fila][j];
            }
            System.out.println("La suma total es: " + suma);
        } else {
            System.out.println("Fila incorrecta");
        }
    }

    public static void sumarColumna(int[][] matriz) {
        int columna;
        int sumaColumna = 0;
        System.out.println("Que columna quieres sumar? (del 1 al 4): ");
        columna = sc.nextInt();

        if (columna >= 1 && columna <= 4) {
            columna = columna - 1;
            for (int i = 0; i < matriz.length; i++) {
                sumaColumna = sumaColumna + matriz[i][columna];
            }
            System.out.println("La suma total de la columna es: " + sumaColumna);
        } else {
            System.out.println("Columna incorrecta");
        }
    }

    public static void sumarDiagonalPrincipal(int[][] matriz) {
        int sumarDiagonalP = 0;
        for (int i = 0; i < matriz.length; i++) {
            sumarDiagonalP = sumarDiagonalP + matriz[i][i];
        }
        System.out.println("La suma total de la diagonal es: " + sumarDiagonalP);
    }

    public static void sumarDiagonalInversa(int[][] matriz) {
        int sumarDiagonalI = 0;
        for (int j = 0; j < matriz.length; j++) {
            sumarDiagonalI = sumarDiagonalI + matriz[j][matriz.length - 1 - j];
        }
        System.out.println("La suma total de la columna diagonal inversa es: " + sumarDiagonalI);
    }

    public static void calcularMedia(int[][] matriz) {
        int suma = 0;
        for (int[] filas : matriz)
            for (int y = 0; y < filas.length; y++)
                suma = suma + filas[y];
        double media = (double) suma / 16;

        System.out.println("La media de la matriz es: "+media);
    }
}
