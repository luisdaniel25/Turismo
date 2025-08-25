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

public class Tiposmedios {

    public int idtipomedio;
    public String nombre;
    public String observacion;

    public int getIdtipomedio() {
        return idtipomedio;
    }

    public void setIdtipomedio(int idtipomedio) {
        this.idtipomedio = idtipomedio;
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

    public void create(JTextField nombre, JTextField observacion) {
        {
            String query = "insert into tbltipomedios (nombre,observacion) VALUES (?,?)";

            try {
                Connection con = Conexion.conectarBD();
                PreparedStatement ps = con.prepareCall(query);

                ps.setString(1, nombre.getText());
                ps.setString(2, observacion.getText());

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

    public void read(JTable paramtablatipomedios) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        paramtablatipomedios.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Observacion");

        //Insertamos modelo creado
        paramtablatipomedios.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tbltipomedios;";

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
            paramtablatipomedios.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

    public void seleccionar(JTable tabletipomedios, JTextField id, JTextField nombre, JTextField observacion) {
// intenta seleccionar la fila
        try {
            int fila = tabletipomedios.getSelectedRow();

            if (fila >= 0) {
                id.setText(tabletipomedios.getValueAt(fila, 0).toString());
                nombre.setText(tabletipomedios.getValueAt(fila, 1).toString());
                observacion.setText(tabletipomedios.getValueAt(fila, 2).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Fila no seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "error de seleccion: " + e.getMessage());
        }

    }

    public void update(JTextField idtipomedio, JTextField nombre, JTextField observacion) {
        try {
            // Establecer los valores desde los campos de texto
            setIdtipomedio(Integer.parseInt(idtipomedio.getText()));
            setNombre(nombre.getText()); // Obtiene el nombre
            setObservacion(observacion.getText());

            // Consulta SQL para actualizar los datos del cliente
            String query = "UPDATE tbltipomedios SET nombre = ?, observacion = ? WHERE idtipomedio = ?";
            // Crear PreparedStatement
            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer los parámetros de la consulta
            ps.setString(1, getNombre());
            ps.setString(2, getObservacion());
            ps.setInt(3, getIdtipomedio());

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas actualizar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro actualizado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

            // Ejecutar la actualización
            int result = ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());

        }
    }

    public void delete(JTextField idtipomedio) {
        try {
            // Establecer el ID del cliente a eliminar
            setIdtipomedio(Integer.parseInt(idtipomedio.getText()));

            // Consulta para eliminar el registro desde la tabla tblclientes
            String query = "DELETE FROM tbltipomedios WHERE idtipomedio = ?";

            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer el parámetro de eliminación (índice 1)
            ps.setInt(1, getIdtipomedio());
            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas eliminar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  Eliminado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }
}
