
import java.util.ArrayDeque;
import java.util.Deque;
import javax.swing.JOptionPane;

public class Main {

    private static Deque<String> Libros = new ArrayDeque<>();

    public static void main(String[] args) {
        try {
            Libros = new ArrayDeque<>();
            mostrarMenu();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void mostrarMenu() {

        char opcion = ' ';

        while (opcion != 'F') {

            String menu = "=== Menú de la biblioteca ===\n"
                    + "A. Añadir libro a la pila\n"
                    + "B. Consultar libro en la parte superior\n"
                    + "C. Retirar libro en la parte superior\n"
                    + "D. Mostrar los libros de la pila\n"
                    + "E. Verificar si la pila está vacía\n"
                    + "F. Salir\n\n"
                    + "Escoge una opción:";

            String entrada = JOptionPane.showInputDialog(menu);

            if (entrada == null) {
                opcion = 'F';
            } else if (!entrada.isEmpty()) {
                opcion = entrada.toUpperCase().charAt(0);
            } else {
                opcion = ' ';
            }

            switch (opcion) {

                case 'A':
                    annadirLibro();
                    break;

                case 'B':
                    consultarLibro();
                    break;

                case 'C':
                    retirarLibro();
                    break;

                case 'D':
                    mostraLibro();
                    break;

                case 'E':
                    verificarLista();
                    break;

                case 'F':
                    JOptionPane.showMessageDialog(null,
                            "Saliendo del programa.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción incorrecta");
            }
        }
    }

    public static void annadirLibro() {
        String nombre = JOptionPane.showInputDialog("Escribe el nombre del libro: ");
        Libros.push(nombre);
    }

    public static void consultarLibro() {
    JOptionPane.showMessageDialog(null ,"El libro que está en la parte superior es: " + Libros.peek());
    }

    public static void retirarLibro() {
        if (Libros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay libros en la lista");
        } else {
            JOptionPane.showMessageDialog(null, "Libro eliminado " + Libros.pop());
        }
    }

    public static void mostraLibro() {

    JOptionPane.showMessageDialog(null, "Los libros en la lista son: " + Libros);
}

    public static void verificarLista() {
        JOptionPane.showMessageDialog(null, "¿La lista está vacía? " +Libros.isEmpty());
    }
}
