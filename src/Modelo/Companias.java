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

public class Companias {

    public int idcompania;
    public String razonSocial;
    public String direccion;
    public String correo;
    public String telefono;
    public String fechaCreacion;
    public String web;

    public int getIdcompania() {
        return idcompania;
    }

    public void setIdcompania(int idcompania) {
        this.idcompania = idcompania;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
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

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    //metodo de insertar datos 
    public void create(JTextField razonsocial, JTextField direccion, JTextField correo, JTextField telefono, JTextField fechacreacion, JTextField web) {
        {
            String query = "insert into tblcompanias (razonsocial, direccion, correo, telefono, fechacreacion, web) VALUES (?, ?, ?, ?, ?, ?)";

            try {
                Connection con = Conexion.conectarBD();
                PreparedStatement ps = con.prepareCall(query);
                ps.setString(1, razonsocial.getText());
                ps.setString(2, direccion.getText());
                ps.setString(3, correo.getText());
                ps.setString(4, telefono.getText());
                ps.setString(5, fechacreacion.getText());
                ps.setString(6, web.getText());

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

    //metodo para buscar informacion en la tabla
    public void read(JTable paramtablacompanias) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        paramtablacompanias.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("IDcompañia");  // La primera columna debe ser la ID
        modelo.addColumn("Razon Social");
        modelo.addColumn("Direccion");
        modelo.addColumn("Correo");
        modelo.addColumn("Telefono");
        modelo.addColumn("Fechacreacion");
        modelo.addColumn("Web");

        //Insertamos modelo creado
        paramtablacompanias.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tblcompanias;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[7];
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

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            paramtablacompanias.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

//    Metodo seleccionar informacion de la tabla
    public void Seleccionar(JTable tablecompania, JTextField idcompania, JTextField razonsocial, JTextField direccion, JTextField correo, JTextField telefono, JTextField fechacreacion, JTextField web) {

//        intento de seleccion de los registros
        try {

            int fila = tablecompania.getSelectedRow();
//            Condicional para contar los mayores a 0
            if (fila >= 0) {
                //recorre de fila en fila
                idcompania.setText(tablecompania.getValueAt(fila, 0).toString());
                razonsocial.setText(tablecompania.getValueAt(fila, 1).toString());
                direccion.setText(tablecompania.getValueAt(fila, 2).toString());
                correo.setText(tablecompania.getValueAt(fila, 3).toString());
                telefono.setText(tablecompania.getValueAt(fila, 4).toString());
                fechacreacion.setText(tablecompania.getValueAt(fila, 5).toString());
                web.setText(tablecompania.getValueAt(fila, 6).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Fila no seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de seleccion " + e.getMessage());
        }
    }

    public void delete(JTextField idcompania) {
        String query = "DELETE FROM tblcompanias WHERE idcompania = ?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, Integer.parseInt(idcompania.getText()));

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

    public void update(JTextField idcompania, JTextField razonsocial, JTextField direccion, JTextField correo, JTextField telefono, JTextField fechacreacion, JTextField web) {
        String query = "UPDATE tblcompanias SET razonsocial = ?, direccion = ?, correo = ?, telefono = ?, fechacreacion = ?, web = ? WHERE idcompania = ?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, razonsocial.getText());
            ps.setString(2, direccion.getText());
            ps.setString(3, correo.getText());
            ps.setString(4, telefono.getText());
            ps.setString(5, fechacreacion.getText());
            ps.setString(6, web.getText());
            ps.setInt(7, Integer.parseInt(idcompania.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas actualizar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  actualizado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }
}
