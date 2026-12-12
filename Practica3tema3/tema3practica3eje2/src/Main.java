
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<String> asignaturas = new ArrayList<>();
    static ArrayList<String> alumnos = new ArrayList<>();

    static double[][] notasAlumnos;

    public static void main(String[] args) {

        asignaturas();
        alumnos();
        notasAlumnos = new double[alumnos.size()][asignaturas.size()];
        introducirNotas();
        mediaProgramacion();
        mediaAlumnos();
    }

    public static void asignaturas() {
        asignaturas.add("Inglés");
        asignaturas.add("Base de datos");
        asignaturas.add("Programación");
        asignaturas.add("Sostenibilidad");
        asignaturas.add("IP");
        asignaturas.add("Digitalización");
        asignaturas.add("Entornos de desarrollo");
        asignaturas.add("Lenguaje de marcas");
    }

    public static void alumnos() {

        String continuar;

        do {
            System.out.println("Introduzca el nombre del alumno: ");
            String nombre = sc.nextLine();

            alumnos.add(nombre);

            System.out.println("¿Quieres introducir otro alumno? (si/no)");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("si"));
    }

    public static void introducirNotas() {

        for (int x = 0; x < alumnos.size(); x++) {

            for (int y = 0; y < asignaturas.size(); y++) {

                System.out.println("¿El alumno " + alumnos.get(x) +
                        " está inscrito en " + asignaturas.get(y) + "? (si/no)");

                String respuesta = sc.nextLine();

                if (respuesta.equalsIgnoreCase("si")) {

                    System.out.println("Escribe la nota: ");
                    double nota = sc.nextDouble();
                    sc.nextLine();
                    notasAlumnos[x][y] = nota;
                } else {
                    notasAlumnos[x][y] = -1;
                }
            }
        }
    }

    public static void mediaProgramacion() {
        double suma = 0;
        int contador = 0;

        for (int x = 0; x < alumnos.size(); x++) {
            if (notasAlumnos[x][2] != -1) {
                suma = suma + notasAlumnos[x][2];
                contador++;
            }
        }
            if (contador > 0) {
                double media = suma / contador;
                System.out.println("La media de Programación es: " + media);
            }
        }
        public static void mediaAlumnos(){
        double suma = 0;
        int contador = 0;
        for (int x = 0; x < alumnos.size(); x++){
            for (int y = 0; y < asignaturas.size(); y++){
                if (notasAlumnos[x][y] !=-1){
                    suma = suma + notasAlumnos[x][y];
                    contador++;
                }
            }
            if (contador > 0){
                double media = suma / contador;
                System.out.println("La media de " + alumnos.get(x) + " es: " + media);
            }
            suma = 0;
            contador = 0;
        }
    }
}


