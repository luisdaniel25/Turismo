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

public class Clientes {

    public int idcliente;
    public String tipoDocumento;
    public int documento;
    public String nombres;
    public String apellidos;
    public String eps;
    public String alergias;
    public String fechaNacimiento;
    public String correo;
    public String estadoCivil;
    public String telefono;
    public String direccion;

    public int getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(int idcliente) {
        this.idcliente = idcliente;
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

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void create(JComboBox tipodocumento, JTextField documento, JTextField nombres, JTextField apellidos, JTextField eps, JTextField alergias, JTextField fechanacimiento, JTextField correo, JTextField estadocivil, JTextField telefono, JTextField direccion) {
        {
            String query = "insert into tblclientes (tipodocumento, documento, nombres, apellidos, eps, alergias, fechanacimiento, correo, estadocivil, telefono , direccion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try {
                Connection con = Conexion.conectarBD();
                PreparedStatement ps = con.prepareCall(query);
                String tipoDoc = (String) tipodocumento.getSelectedItem();
                ps.setString(1, tipoDoc);
                ps.setInt(2, Integer.parseInt(documento.getText()));
                ps.setString(3, nombres.getText());
                ps.setString(4, apellidos.getText());
                ps.setString(5, eps.getText());
                ps.setString(6, alergias.getText());
                ps.setString(7, fechanacimiento.getText());
                ps.setString(8, correo.getText());
                ps.setString(9, estadocivil.getText());
                ps.setString(10, telefono.getText());
                ps.setString(11, direccion.getText());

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

    public void read(JTable tablaclientes) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        tablaclientes.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Tipodocumento");
        modelo.addColumn("Documento");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("EPS");
        modelo.addColumn("Alergias");
        modelo.addColumn("Fecha nacimiento");
        modelo.addColumn("Correo");
        modelo.addColumn("Estado Civil");
        modelo.addColumn("Telefono");
        modelo.addColumn("Direccion");

        //Insertamos modelo creado
        tablaclientes.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tblclientes;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[12];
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
                datos[10] = rs.getString(11);
                datos[11] = rs.getString(12);

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            tablaclientes.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }
//metodo para seleccionar registro

    public void seleccionar(JTable tablecliente, JTextField id, JComboBox tipodocumento, JTextField documento, JTextField nombre, JTextField apellido, JTextField eps, JTextField alergias, JTextField fechanacimiento, JTextField correo, JTextField estadocivil, JTextField telefono, JTextField Direccion) {

        try {

            int fila = tablecliente.getSelectedRow();
//            Condicional para contar los mayores a 0
            if (fila >= 0) {
                //recorre de fila en fila
                id.setText(tablecliente.getValueAt(fila, 0).toString());
                tipodocumento.setSelectedItem(tablecliente.getValueAt(fila, 1).toString());
                documento.setText(tablecliente.getValueAt(fila, 2).toString());
                nombre.setText(tablecliente.getValueAt(fila, 3).toString());
                apellido.setText(tablecliente.getValueAt(fila, 4).toString());
                eps.setText(tablecliente.getValueAt(fila, 5).toString());
                alergias.setText(tablecliente.getValueAt(fila, 6).toString());
                fechanacimiento.setText(tablecliente.getValueAt(fila, 7).toString());
                correo.setText(tablecliente.getValueAt(fila, 8).toString());
                estadocivil.setText(tablecliente.getValueAt(fila, 9).toString());
                telefono.setText(tablecliente.getValueAt(fila, 10).toString());
                Direccion.setText(tablecliente.getValueAt(fila, 11).toString());
            } else {
                JOptionPane.showMessageDialog(null, "Fila no seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de seleccion " + e.getMessage());
        }
    }

    public void update(JTextField idcliente, JComboBox tipodocumento, JTextField documento, JTextField nombre, JTextField apellido, JTextField eps, JTextField alergias, JTextField fechanacimiento, JTextField correo, JTextField estadocivil, JTextField telefono, JTextField Direccion) {
        try {
            // Establecer los valores desde los campos de texto
            setIdcliente(Integer.parseInt(idcliente.getText())); // Obtiene el ID del cliente
            setTipoDocumento(tipodocumento.getSelectedItem().toString()); // Obtiene el tipo de documento
            setDocumento(Integer.parseInt(documento.getText())); // Obtiene el documento (se asume que es un número entero)
            setNombres(nombre.getText()); // Obtiene el nombre
            setApellidos(apellido.getText()); // Obtiene el apellido
            setEps(eps.getText()); // Obtiene la EPS
            setAlergias(alergias.getText()); // Obtiene las alergias
            setFechaNacimiento(fechanacimiento.getText()); // Convierte el texto a Date (debe estar en formato yyyy-MM-dd)
            setCorreo(correo.getText()); // Obtiene el correo
            setEstadoCivil(estadocivil.getText()); // Obtiene el estado civil
            setTelefono(telefono.getText()); // Obtiene el teléfono
            setDireccion(Direccion.getText()); // Obtiene la dirección

            // Consulta SQL para actualizar los datos del cliente
            String query = "UPDATE tblclientes SET tipodocumento = ?, documento = ?, nombres = ?, apellidos = ?, eps = ?, alergias = ?, fechanacimiento = ?, correo = ?, estadocivil = ?, telefono = ?, direccion = ? WHERE idcliente = ?";

            // Crear PreparedStatement
            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer los parámetros de la consulta
            ps.setString(1, getTipoDocumento()); 
            ps.setInt(2, getDocumento()); 
            ps.setString(3, getNombres()); 
            ps.setString(4, getApellidos());
            ps.setString(5, getEps()); 
            ps.setString(6, getAlergias()); 
            ps.setString(7, getFechaNacimiento()); 
            ps.setString(8, getCorreo()); 
            ps.setString(9, getEstadoCivil()); 
            ps.setString(10, getTelefono()); 
            ps.setString(11, getDireccion());
            ps.setInt(12, getIdcliente());

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas ACTUALIZAR el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  ACTUALIZADO");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");
            }
            // Ejecutar la actualización
            int result = ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());

        }
    }

    public void delete(JTextField idcliente) {
        try {
            // Establecer el ID del cliente a eliminar
            setIdcliente(Integer.parseInt(idcliente.getText()));

            // Consulta para eliminar el registro desde la tabla tblclientes
            String query = "DELETE FROM tblclientes WHERE idcliente = ?";

            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer el parámetro de eliminación (índice 1)
            ps.setInt(1, getIdcliente());
            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas eliminar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  Eliminado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
