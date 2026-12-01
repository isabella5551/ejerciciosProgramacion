import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe un texto: ");
        String texto = sc.nextLine();

        int[] contador = new int[texto.length()];
        char[] letras = new char[texto.length()];
        int cantidadLetras = 0;

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            boolean encontrado = false;

            for (int x = 0; x < letras.length; x++) {
                if (letras[x] == letra) {
                    contador[x]++;
                    encontrada = true;
                    break;
                }
            }
            if (encontrada == false) {
                letras[cantidadLetras] = letra;
                contador[cantidadLetras] = 1;
                cantidadLetras++;
            }
        }
        System.out.println("EL RESULTADO ES: ");

        for (int i = 0; i < cantidadLetras; i++) {
            System.out.println("La letra " + letras[i] +
                    " aparece " + contador[i] + " veces.");
        }

                }
            }
        }
    }
}