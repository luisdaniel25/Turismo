package Modelo;

import Controlador.Conexion;

import Vista.Frmloguin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class RegistroUsuario {

    private int idusuario;
    private String usuario;
    private String Contrasena;

    public int getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(int idusuario) {
        this.idusuario = idusuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return Contrasena;
    }

    public void setContrasena(String Contrasena) {
        this.Contrasena = Contrasena;
    }

    //meotodo para crear usuarios 
    public void create(JTextField usuario, JPasswordField contrasena) {
        String query = "INSERT INTO tbl_usuarios (usuario, contrasena) VALUES (?, ?)";

        try {
            Connection con = Conexion.conectarBD(); // abrimos la conexión
            PreparedStatement ps = con.prepareCall(query); // preparamos la transacción
            String contra = String.valueOf(contrasena.getPassword());

            ps.setString(1, usuario.getText());
            ps.setString(2, contra);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Datos insertados exitosamente.");
            } else {
                System.out.println("No se pudo insertar el registro.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void read(JTable tablaUsuario) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        tablaUsuario.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Usuario");
        modelo.addColumn("Contraseña");

        //Insertamos modelo creado
        tablaUsuario.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tbl_usuarios ";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[3];
        Statement st;

        try {
            st = Conexion.conectarBD().createStatement();
            //Resultados 
            ResultSet rs = st.executeQuery(query);

            //recorremos por medio de la informacion
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            tablaUsuario.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

    public void seleccionar(JTable tablausuario, JTextField idusuario, JTextField usuario, JPasswordField contrasena) {

        try {
            int filas = tablausuario.getSelectedRow();

            if (filas >= 0) {
                idusuario.setText(tablausuario.getValueAt(filas, 0).toString());
                usuario.setText(tablausuario.getValueAt(filas, 1).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Filas no seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar la fila: " + e.getMessage());
        }
    }

    public void update(JTextField idusuario, JTextField usuario, JPasswordField contrasena) {
        try {
            // Establecer los valores desde los campos de texto
            setIdusuario(Integer.parseInt(idusuario.getText()));
            setUsuario(usuario.getText());
            setContrasena(new String(contrasena.getPassword()));

            // Consulta SQL para actualizar los datos del usuario
            String query = "UPDATE tbl_usuarios SET usuario = ?, contrasena = ? WHERE idusuario = ? ";

            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            ps.setString(1, getUsuario());
            ps.setString(2, getContrasena());
            ps.setInt(3, getIdusuario());

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Deseas actualizar el registro?" + idusuario.getText());

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Registro actualizado  No" + idusuario.getText());
            } else {
                JOptionPane.showMessageDialog(null, "Operación cancelada");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }

    public void delete(JTextField idusuario) {
        String query = "DELETE FROM tbl_usuarios WHERE idusuario = ? ";
        try {
            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);
            setIdusuario(Integer.parseInt(idusuario.getText()));

            ps.setInt(1, getIdusuario());

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Deseas eliminar el registro numero " + idusuario.getText() + "?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showMessageDialog(null, "Registro con ID " + idusuario.getText() + " eliminado correctamente.");

            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

            // Preguntar al usuario si realmente desea eliminar el registro
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public boolean login(JTextField usuario, JPasswordField contrasena) {
        try {

            //Guardar resultado temporal
            ResultSet rs = null;
            //preparar la transaccion
            PreparedStatement ps = null;
            //conectar
            Conexion conectar = new Conexion();

            //Script 
            String Query = "SELECT * FROM tbl_usuarios WHERE usuario = ? AND contrasena = ?";

            //preparamos la consulta
            ps = conectar.conectarBD().prepareStatement(Query);

            //convertir la contraseña
            String contra = String.valueOf(contrasena.getPassword());

            ps.setString(1, usuario.getText());
            ps.setString(2, contra);

            //ejecutar la 
            rs = ps.executeQuery();

            //validacion de usuario
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "El usuario es correcto ");
                Frmloguin login = new Frmloguin();
                login.setVisible(true);
                login.dispose();
                //retorno del resultado
                return true;

            } else {
                JOptionPane.showMessageDialog(null, "Usuario Incorrecto");
                return false;
            }

        } catch (Exception e) {
            System.err.println("Error" + e.getMessage());
            return false;
        }
    }
}
