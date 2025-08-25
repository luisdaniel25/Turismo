package Modelo;

import Controlador.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class Promotores {

    public int idpromotor;
    public String Tipodocumento;
    public int documento;
    public String nombres;
    public String apellidos;
    public String direccion;
    public String correopersonal;
    public String correocorp;
    public String fechanacimiento;
    public String telefono;

    public int getIdpromotor() {
        return idpromotor;
    }

    public void setIdpromotor(int idpromotor) {
        this.idpromotor = idpromotor;
    }

    public String getTipodocumento() {
        return Tipodocumento;
    }

    public void setTipodocumento(String Tipodocumento) {
        this.Tipodocumento = Tipodocumento;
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

    public String getCorreopersonal() {
        return correopersonal;
    }

    public void setCorreopersonal(String correopersonal) {
        this.correopersonal = correopersonal;
    }

    public String getCorreocorp() {
        return correocorp;
    }

    public void setCorreocorp(String correocorp) {
        this.correocorp = correocorp;
    }

    public String getFechanacimiento() {
        return fechanacimiento;
    }

    public void setFechanacimiento(String fechanacimiento) {
        this.fechanacimiento = fechanacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void create(JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField direccion, JTextField correopersonal, JTextField correocorp, JTextField fechanacimiento, JTextField telefono) {
        {
            String query = "insert into tblpromotores (tipodocumento, documento,nombres,apellidos ,direccion ,correopersonal,correocorp,fechanacimiento,telefono) VALUES (?,?,?,?,?,?,?,?,?)";

            try {
                Connection con = Conexion.conectarBD();
                //prepara la transaccion
                PreparedStatement ps = con.prepareStatement(query);
                String tipoDoc = (String) tipodocumento.getSelectedItem();

                ps.setString(1, tipoDoc);
                ps.setInt(2, Integer.parseInt(documento.getText()));
                ps.setString(3, nombres.getText());
                ps.setString(4, apellidos.getText());
                ps.setString(5, direccion.getText());
                ps.setString(6, correopersonal.getText());
                ps.setString(7, correocorp.getText());
                ps.setString(8, fechanacimiento.getText());
                ps.setString(9, telefono.getText());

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

    public void read(JTable paramtablapromotor) {

        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        paramtablapromotor.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Tipo_Documento");
        modelo.addColumn("Documento");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Direccion");
        modelo.addColumn("Correo Personal");
        modelo.addColumn("Correo Corporativo");
        modelo.addColumn("Fecha Nacimiento");
        modelo.addColumn("Telefono");

        paramtablapromotor.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tblpromotores;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[10];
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
                datos[9] = rs.getString(10);

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            paramtablapromotor.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

    public void seleccionar(JTable tablepromotores, JTextField idpromotor, JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField direccion, JTextField correopersonal, JTextField correocorp, JTextField fechanacimiento, JTextField telefono) {

        try {

            int fila = tablepromotores.getSelectedRow();
//            Condicional para contar los mayores a 0
            if (fila >= 0) {
                //recorre de fila en fila
                idpromotor.setText(tablepromotores.getValueAt(fila, 0).toString());
                tipodocumento.setSelectedItem(tablepromotores.getValueAt(fila, 1).toString());
                documento.setText(tablepromotores.getValueAt(fila, 2).toString());
                nombres.setText(tablepromotores.getValueAt(fila, 3).toString());
                apellidos.setText(tablepromotores.getValueAt(fila, 4).toString());
                direccion.setText(tablepromotores.getValueAt(fila, 5).toString());
                correopersonal.setText(tablepromotores.getValueAt(fila, 6).toString());
                correocorp.setText(tablepromotores.getValueAt(fila, 7).toString());
                fechanacimiento.setText(tablepromotores.getValueAt(fila, 8).toString());
                telefono.setText(tablepromotores.getValueAt(fila, 9).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Fila seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de seleccion " + e.getMessage());
        }
    }

    public void update(JTextField idpromotor, JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField direccion, JTextField correopersonal, JTextField correocorp, JTextField fechanacimiento, JTextField telefono) {
        try {
            // Establecer los valores desde los campos de texto
            setIdpromotor(Integer.parseInt(idpromotor.getText()));
            setTipodocumento(tipodocumento.getSelectedItem().toString());
            setDocumento(Integer.parseInt(documento.getText()));
            setNombres(nombres.getText());
            setApellidos(apellidos.getText());
            setDireccion(direccion.getText());
            setCorreopersonal(correopersonal.getText());
            setCorreocorp(correocorp.getText());
            setFechanacimiento(fechanacimiento.getText());
            setTelefono(telefono.getText());

            // Consulta SQL para actualizar los datos del cliente
            String query = "UPDATE tblpromotores SET tipodocumento = ?, documento = ?, nombres = ?, apellidos = ?, direccion = ?, correopersonal = ?, correocorp = ?, fechanacimiento = ?, telefono = ? WHERE idpromotor = ?";

            // Crear PreparedStatement
            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer los parámetros de la consulta
            ps.setString(1, getTipodocumento());
            ps.setInt(2, getDocumento());
            ps.setString(3, getNombres());
            ps.setString(4, getApellidos());
            ps.setString(5, getDireccion());
            ps.setString(6, getCorreopersonal());
            ps.setString(7, getCorreocorp());
            ps.setString(8, getFechanacimiento());
            ps.setString(9, getTelefono());
            ps.setInt(10, getIdpromotor());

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

    public void delete(JTextField idpromotor) {
        try {
            // Establecer el ID del cliente a eliminar
            setIdpromotor(Integer.parseInt(idpromotor.getText()));

            // Consulta para eliminar el registro desde la tabla tblclientes
            String query = "DELETE FROM tblpromotores  WHERE idpromotor = ?";

            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer el parámetro de eliminación (índice 1)
            ps.setInt(1, getIdpromotor());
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
