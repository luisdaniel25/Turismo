package Modelo;

import Controlador.Conexion;
import javax.swing.JOptionPane;

public class Test {

    public static void main(String[] args) {

        Conexion test = new Conexion();

        if (test.conectarBD() != null) {
            JOptionPane.showMessageDialog(null, "Conectado a la base datos");
        } else {
            JOptionPane.showMessageDialog(null, "No conectado a la base datos");
        }
    }
}
