import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

        String mesIntroducido = JOptionPane.showInputDialog("Escribe un mes:");

        boolean encontrado = false;

        for (int i = 0; i < meses.length; i++) {

            if (meses[i].equalsIgnoreCase(mesIntroducido)) {
                encontrado = true;
            }
        }
            if (encontrado == true) {
                JOptionPane.showMessageDialog(null,"Mes correcto");

            }
            else
                JOptionPane.showMessageDialog(null,"Mes no valido");
            }
        }
