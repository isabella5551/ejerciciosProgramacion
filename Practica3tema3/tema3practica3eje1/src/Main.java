import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static Set<String> porteros = new HashSet<>();
    private static Set<String> defensas = new HashSet<>();
    private static Set<String> delanteros = new HashSet<>();
    private static Set<String> centrocampistas = new HashSet<>();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        int opcion;
        do {
            System.out.println("====MERCADO DE INVIERNO====");
            System.out.println("1. Dar de alta ");
            System.out.println("2. Dar de baja ");
            System.out.println("3. Modificar un jugador");
            System.out.println("4. Mostrar jugadores");
            System.out.println("5. Salir");

            System.out.println("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    darAlta();
                    break;

                case 2:
                    darBaja();
                    break;

                case 3:
                    modificar();
                    break;

                case 4:
                    mostraJugadores();
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción incorrecta");
            }

        } while (opcion != 5);
    }

    public static void darAlta() {

        System.out.println("Introduce el nombre del jugador:");
        String nombre = sc.nextLine();

        System.out.println("¿Qué posición ocupa?");
        System.out.println("1. Portero");
        System.out.println("2. Defensa");
        System.out.println("3. Delantero");
        System.out.println("4. Centrocampista");

        int opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {

            case 1:
                porteros.add(nombre);
                break;

            case 2:
                defensas.add(nombre);
                break;

            case 3:
                delanteros.add(nombre);
                break;

            case 4:
                centrocampistas.add(nombre);
                break;

            default:
                System.out.println("Opción incorrecta");
                
        }
    }

    public static void darBaja() {

        System.out.println("Introduce el nombre del jugador que quieres eliminar:");
        String nombre = sc.nextLine();

        System.out.println("¿Qué posición ocupa?");
        System.out.println("1. Portero");
        System.out.println("2. Defensa");
        System.out.println("3. Delantero");
        System.out.println("4. Centrocampista");
        int opcion = sc.nextInt();
        sc.nextLine();

        boolean eliminado = false;

        switch (opcion) {

            case 1:
                eliminado = porteros.remove(nombre);
                break;

            case 2:
                eliminado = defensas.remove(nombre);
                break;

            case 3:
                eliminado = delanteros.remove(nombre);
                break;

            case 4:
                eliminado = centrocampistas.remove(nombre);
                break;

            default:
                System.out.println("Opción incorrecta");
                return;
        }

        if (eliminado) {
            System.out.println("Jugador eliminado correctamente.");
        } else {
            System.out.println("El jugador no existe en ese conjunto.");
        }
    }

    public static void modificar() {
        System.out.println("Introducce el nombre actual del jugador: ");
        String nombreActual = sc.nextLine();

        System.out.println("Que posición ocupa el jugador?");
        System.out.println("1. Portero");
        System.out.println("2. Defensa");
        System.out.println("3. Delantero");
        System.out.println("4. Centrocampista");

        int opcion = sc.nextInt();
        sc.nextLine();

        System.out.println("Introduce el nuevo nombre:");
        String nombreNuevo = sc.nextLine();

        boolean modificado = false;


        switch (opcion) {

            case 1:
                if (porteros.remove(nombreActual)) {
                    porteros.add(nombreNuevo);
                    modificado = true;
                }
                break;

            case 2:
                if (defensas.remove(nombreActual)) {
                    defensas.add(nombreNuevo);
                    modificado = true;
                }
                break;

            case 3:
                if (delanteros.remove(nombreActual)) {
                    delanteros.add(nombreNuevo);
                    modificado = true;
                }
                break;

            case 4:
                if (centrocampistas.remove(nombreActual)) {
                    centrocampistas.add(nombreNuevo);
                    modificado = true;
                }
                break;

            default:
                System.out.println("Opción incorrecta");
                return;
        }

        if (modificado) {
            System.out.println("Jugador modificado correctamente");
        } else {
            System.out.println("El jugador no existe");
        }
    }
    public static void mostraJugadores(){
        System.out.println("==JUGADORES INSCRITOS==");
        System.out.println(" Porteros \n" + porteros);
        System.out.println(" Defensas \n" + defensas);
        System.out.println(" Delanteros \n" + delanteros);
        System.out.println(" Centrocampistas \n" + centrocampistas);
    }
}
