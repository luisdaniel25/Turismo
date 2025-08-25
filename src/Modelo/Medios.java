package Modelo;

import Controlador.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class Medios {

    public int idmedios;
    public String nombre;
    public String observacion;
    public int idtipomedio;

    public int getIdmedios() {
        return idmedios;
    }

    public void setIdmedios(int idmedios) {
        this.idmedios = idmedios;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getIdtipomedio() {
        return idtipomedio;
    }

    public void setIdtipomedio(int idtipomedio) {
        this.idtipomedio = idtipomedio;
    }

    public void create(JTextField nombre, JTextField observacion, JTextField idtipomedio) {
        {
            String query = "insert into tblmedios (nombre,observacion,idtipomedio) VALUES (?,?,?)";

            try {
                Connection conectar = Conexion.conectarBD();
                //prepara la transaccion
                PreparedStatement ps = conectar.prepareCall(query);
                ps.setString(1, nombre.getText());
                ps.setString(2, observacion.getText());
                ps.setInt(3, Integer.parseInt(idtipomedio.getText()));

                int filasAfectadas = ps.executeUpdate();
                if (filasAfectadas > 0) {
                    System.out.println("Datos insertados exitosamente.");
                } else {
                    System.out.println("No se pudo insertar el registro.");
                }

            } catch (SQLException e) {
                System.out.println("Error al insertar dato" + e.getMessage());
            }
        }
    }

    public void read(JTable paramtablamedios) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        paramtablamedios.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Observacion");
        modelo.addColumn("ID tipo medio");

        //Insertamos modelo creado
        paramtablamedios.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tblmedios;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[4];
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

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            paramtablamedios.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }
//    metodo de seleccion de informacion en la tabla

    public void seleccionarDatos(JTable tablemedios, JTextField id, JTextField nombre, JTextField observacion, JTextField idtipomedio) {
// intenta seleccionar la fila
        try {
            int fila = tablemedios.getSelectedRow();

            if (fila >= 0) {
                id.setText(tablemedios.getValueAt(fila, 0).toString());
                nombre.setText(tablemedios.getValueAt(fila, 1).toString());
                observacion.setText(tablemedios.getValueAt(fila, 2).toString());
                idtipomedio.setText(tablemedios.getValueAt(fila, 3).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Fila no seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "error de seleccion: " + e.getMessage());
        }
    }

    public void delete(JTextField idmedios) {

        String query = "DELETE FROM tblmedios WHERE idmedio = ?";

        try (Connection conectar = Conexion.conectarBD(); PreparedStatement ps = conectar.prepareStatement(query)) {

            ps.setInt(1, Integer.parseInt(idmedios.getText()));
            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas eliminar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  Eliminado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

        } catch (SQLException e) {
            System.out.println("error" + e.getMessage());
        }
    }

    public void update(JTextField idmedios, JTextField nombre, JTextField observacion, JTextField idtipomedio) {

        String query = "UPDATE tblmedios SET nombre = ?, observacion = ?, idtipomedio = ? WHERE idmedio = ?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, nombre.getText());
            ps.setString(2, observacion.getText());
            ps.setString(3, idtipomedio.getText());
            ps.setInt(4, Integer.parseInt(idmedios.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas actualizar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  Actualizado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");
                int result = ps.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
