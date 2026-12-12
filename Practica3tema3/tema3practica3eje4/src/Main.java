import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static Map<String, String> contactos;
    public static void main(String[] args){
try {
    contactos = new HashMap<>();
    mostrarMenu();
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e.getMessage());
}
    }
    private static void mostrarMenu(){
        char opcion = ' ';

        while (opcion !='6' );

        String menu = "===MENÚ===\n"
                + "1. Añadir un nuevo número \n"
                + "2. Borrar un número \n"
                + "3. Buscar un número \n"
                + "4. Borrar por nombre \n"
                + "5. Buscar por nombre \n"
                + "6. Salir\n\n"
                + "Escoge una opción";
        String entrada = JOptionPane.showInputDialog(menu);
        if (entrada == null){
            opcion = '6';
        } else if (!entrada.isEmpty()) {
            opcion = entrada.toLowerCase().charAt(0);
        }else {
            opcion = ' ';
        }

        switch (opcion){
            
        }
    }
}