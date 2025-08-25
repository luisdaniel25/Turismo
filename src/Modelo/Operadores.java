package Modelo;

import Controlador.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class Operadores {

    public int idoperador;
    public String tipoDocumento;
    public int documento;
    public String nombres;
    public String apellidos;
    public String direccion;
    public String correo;
    public String telefono;
    public int idvehiculo;

    public int getIdoperador() {
        return idoperador;
    }

    public void setIdoperador(int idoperador) {
        this.idoperador = idoperador;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public int getDocumento() {
        return documento;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getIdvehiculo() {
        return idvehiculo;
    }

    public void setIdvehiculo(int idvehiculo) {
        this.idvehiculo = idvehiculo;
    }

    public void create(JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField direccion, JTextField correo, JTextField telefono, JTextField idvehiculo) {
        {
            String query = "INSERT INTO tbloperadores (tipodocumento, documento, nombres, apellidos, direccion, correo, telefono, idvehiculo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try {
                Connection con = Conexion.conectarBD();
                PreparedStatement ps = con.prepareCall(query);
                ps.setString(1, tipodocumento.getSelectedItem().toString());
                ps.setInt(2, Integer.parseInt(documento.getText()));
                ps.setString(3, nombres.getText());
                ps.setString(4, apellidos.getText());
                ps.setString(5, direccion.getText());
                ps.setString(6, correo.getText());
                ps.setString(7, telefono.getText());
                ps.setInt(8, Integer.parseInt(idvehiculo.getText()));

                int filasAfectadas = ps.executeUpdate();
                if (filasAfectadas > 0) {
                    JOptionPane.showMessageDialog(null, "Datos insertados exitosamente.");
                } else {
                    System.out.println("No se pudo insertar el registro.");
                }

            } catch (SQLException e) {
                System.out.println("Error al insertar dato" + e.getMessage());
            }
        }
    }

    //Codigo de buscar tablas
    public void read(JTable tablaoperadores) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        tablaoperadores.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID vehiculo");
        modelo.addColumn("Tipodocumento");
        modelo.addColumn("Documento");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Direccion");
        modelo.addColumn("Correo");
        modelo.addColumn("Telefono");
        modelo.addColumn("ID vehiculo");

        //Insertamos modelo creado
        tablaoperadores.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tbloperadores;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[9];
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
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                datos[7] = rs.getString(8);
                datos[8] = rs.getString(9);

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            tablaoperadores.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

    //metodo para seleccionar la informacion de la tabla operadores
    public void seleccionar(JTable tableoperadores, JTextField idpromotor, JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField direccion, JTextField correo, JTextField telefono, JTextField idvehiculo) {
        try {
            int fila = tableoperadores.getSelectedRow();
            if (fila >= 0) {
                idpromotor.setText(tableoperadores.getValueAt(fila, 0).toString());
                tipodocumento.setSelectedItem(tableoperadores.getValueAt(fila, 1).toString());
                documento.setText(tableoperadores.getValueAt(fila, 2).toString());
                nombres.setText(tableoperadores.getValueAt(fila, 3).toString());
                apellidos.setText(tableoperadores.getValueAt(fila, 4).toString());
                direccion.setText(tableoperadores.getValueAt(fila, 5).toString());
                correo.setText(tableoperadores.getValueAt(fila, 6).toString());
                telefono.setText(tableoperadores.getValueAt(fila, 7).toString());
                idvehiculo.setText(tableoperadores.getValueAt(fila, 8).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Fila no seleccionada");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de selección: " + e.getMessage());
        }
    }

    public void delete(JTextField idoperador) {

        String query = "DELETE FROM tbloperadores WHERE idoperador = ?";
        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, Integer.parseInt(idoperador.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas eliminar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  Eliminado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void update(JTextField idoperador, JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField direccion, JTextField correo, JTextField telefono, JTextField idvehiculo) {
        String query = "UPDATE tbloperadores SET tipodocumento = ?,documento = ?,nombres = ?,apellidos = ?,direccion = ?,correo = ?, telefono = ?,idvehiculo = ?  WHERE idoperador = ?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, tipodocumento.getSelectedItem().toString());
            ps.setInt(2, Integer.parseInt(documento.getText()));
            ps.setString(3, nombres.getText());
            ps.setString(4, apellidos.getText());
            ps.setString(5, direccion.getText());
            ps.setString(6, correo.getText());
            ps.setString(7, telefono.getText());
            ps.setInt(8, Integer.parseInt(idvehiculo.getText()));
            ps.setInt(9, Integer.parseInt(idoperador.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Deseas actualizar el registro?");
            if (respuesta == JOptionPane.OK_OPTION) {
                ps.executeUpdate(); // Mejor usar executeUpdate() para UPDATEs
                JOptionPane.showMessageDialog(null, "Registro actualizado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Operación cancelada.");
            }

        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al convertir campos numéricos: " + e.getMessage());
        }
    }

}
