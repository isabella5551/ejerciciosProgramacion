import javax.swing.*;

public class Main {
    private static final String[] ARRAYPRODUCTOS={"10","23", "30", "47", "55", "65","135","256", "526", "663"};
    void main(String[] args){
        try {
            char continuar;

            do {
                int posicion = solicitarCodigo();
                int unidades= solicitarUnidades();

                arrayUnidades[posicion]=arrayUnidades[posicion] + unidades;

                continuar=controlContinuar();
            }
            while (continuar == 's');

            ordenDatos();
            salidaDatos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Incorrecto");
        }
    }
}
