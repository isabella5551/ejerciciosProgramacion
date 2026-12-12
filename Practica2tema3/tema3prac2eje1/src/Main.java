import javax.swing.*;
import java.util.ArrayList;

public class Main {
    static ArrayList<Double> numeros = new ArrayList<>();
    public static void main(String[] args){
        ingresarNumeros();
        menu();


    }
    public static void menu() {

        int opcion;

        do {
            String menu = JOptionPane.showInputDialog(
                    "===== MENU =====" +
                            "\n1. Mostrar maximo y minimo" +
                            "\n2. Buscar un numero" +
                            "\n3. Borrar número" +
                            "\n4. ArrayLists en Array" +
                            "\n5. elementosContenidos" +
                            "\n0. Salir" +
                            "\n\nElige una opcion:"
            );

            opcion = Integer.parseInt(menu);

            switch (opcion) {

                case 1:
                    mostrarMaximoMinimo();
                    break;

                case 2:
                    buscarNumero();
                    break;

                case 3:
                    borrarNumero();
                    break;

                case 4:
                    arraylistEnArray();
                    break;
                case 5:
                    elementosContenidos();
                case 0:
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }

        } while (opcion != 0);
    }
    public static void ingresarNumeros() {
        String continuar;
        do {
            Double numero = Double.parseDouble(JOptionPane.showInputDialog
                    ("Introduce un número decimal: "));
            numeros.add(numero);
            continuar = JOptionPane.showInputDialog("Quieres introducir otro número? (si/no)");
        }while (continuar.equalsIgnoreCase("si"));
    }
    public static void mostrarMaximoMinimo(){
        double maximo = numeros.get(0);
        double minimo = numeros.get(0);


        for (int i = 0; i < numeros.size(); i++){
            if (numeros.get(i) > maximo) {
                maximo = numeros.get(i);
            }
            if (numeros.get(i)< minimo){
                minimo = numeros.get(i);
            }
        }
        JOptionPane.showMessageDialog(null, "\nEl número maximo es: " + maximo + "\nEl minimo es: " + minimo);
    }
    public static void buscarNumero() {
        double numero = pedirNumero();

        if (numeros.contains(numero))
            JOptionPane.showMessageDialog(null, "El número se encuntra en la lista");
        else
            JOptionPane.showMessageDialog(null, "El número que escribio no se encontra en la lsita");
    }
    public static double pedirNumero() {
        double numero = Double.parseDouble(
                JOptionPane.showInputDialog("Introduce el numero que quieres buscar:")
        );
        return numero;
    }
    public static void borrarNumero(){
        double numero = pedirNumero();

        if (numeros.contains(numero)) {
            numeros.remove(numero);
            JOptionPane.showMessageDialog(null, "El número se elimino correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "El número no se encuntra en la lista");
        }
    }
    public static void arraylistEnArray(){
        Double[] array = numeros.toArray(new Double[0]);
        for (int i = 0; i < array.length; i++) {
            JOptionPane.showMessageDialog(null, array[i]);
        }
    }
    public static void elementosContenidos(){
        if (!numeros.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La lista contiene " + numeros.size() + " elementos.");
        }
    }
}
