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

public class Vehiculos {

    public int idvehiculos;
    public String matricula;
    public String marca;
    public int puestos;
    public String modelo;
    public int numeroMotor;
    public String categoria;
    public int idtipotransporte;

    public int getIdvehiculos() {
        return idvehiculos;
    }

    public void setIdvehiculos(int idvehiculos) {
        this.idvehiculos = idvehiculos;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPuestos() {
        return puestos;
    }

    public void setPuestos(int puestos) {
        this.puestos = puestos;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumeroMotor() {
        return numeroMotor;
    }

    public void setNumeroMotor(int numeroMotor) {
        this.numeroMotor = numeroMotor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getIdtipotransporte() {
        return idtipotransporte;
    }

    public void setIdtipotransporte(int idtipotransporte) {
        this.idtipotransporte = idtipotransporte;
    }

    public void create(JTextField matricula, JTextField marca, JTextField puestos, JTextField modelo, JTextField numeromotor, JTextField categoria, JTextField idtipotransporte) {

        String query = "insert into tblvehiculos (matricula, marca, puestos, modelo, numeromotor,categoria,idtipotransporte) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = Conexion.conectarBD();
            PreparedStatement ps = con.prepareCall(query);
            ps.setString(1, matricula.getText());
            ps.setString(2, marca.getText());
            ps.setInt(3, Integer.parseInt(puestos.getText()));
            ps.setString(4, modelo.getText());
            ps.setInt(5, Integer.parseInt(numeromotor.getText()));
            ps.setString(6, categoria.getText());
            ps.setInt(7, Integer.parseInt(idtipotransporte.getText()));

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

    public void read(JTable paramtablavehiculos) {
        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        paramtablavehiculos.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Matricula");
        modelo.addColumn("Marca");
        modelo.addColumn("Puestos");
        modelo.addColumn("Modelo");
        modelo.addColumn("Numero Motor");
        modelo.addColumn("Categoria");
        modelo.addColumn("ID tipo transporte");

        //Insertamos modelo creado
        paramtablavehiculos.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tblvehiculos;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[8];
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

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            paramtablavehiculos.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

    public void Seleccionar(JTable tablavehiculos, JTextField idvehiculos, JTextField matricula, JTextField marca, JTextField puestos, JTextField modelo, JTextField numeromotor, JTextField categoria, JTextField idtipotransporte) {

        try {
            int filas = tablavehiculos.getSelectedRow();
            if (filas >= 0) {
                idvehiculos.setText(tablavehiculos.getValueAt(filas, 0).toString());
                matricula.setText(tablavehiculos.getValueAt(filas, 1).toString());
                marca.setText(tablavehiculos.getValueAt(filas, 2).toString());
                puestos.setText(tablavehiculos.getValueAt(filas, 3).toString());
                modelo.setText(tablavehiculos.getValueAt(filas, 4).toString());
                numeromotor.setText(tablavehiculos.getValueAt(filas, 5).toString());
                categoria.setText(tablavehiculos.getValueAt(filas, 6).toString());
                idtipotransporte.setText(tablavehiculos.getValueAt(filas, 7).toString());

            } else {
                JOptionPane.showMessageDialog(null, "Fila seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "error al seleccionar fila:" + e.getMessage());
        }

    }

    public void delete(JTextField idvehiculo, JTextField matricula, JTextField marca, JTextField puestos, JTextField modelo, JTextField numeromotor, JTextField categoria, JTextField idtipotransporte) {

        String query = "DELETE FROM tblvehiculos WHERE idvehiculo = ?";
        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, Integer.parseInt(idvehiculo.getText()));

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

    public void update(JTextField idvehiculo, JTextField matricula, JTextField marca, JTextField puestos, JTextField modelo, JTextField numeromotor, JTextField categoria, JTextField idtipotransporte) {

        String query = "UPDATE tblvehiculos SET matricula = ?, marca = ?, puestos = ?, modelo = ?, numeromotor = ?, categoria = ?, idtipotransporte = ? WHERE idvehiculo = ?";
        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, matricula.getText());
            ps.setString(2, marca.getText());
            ps.setInt(3, Integer.parseInt(puestos.getText()));
            ps.setString(4, modelo.getText());
            ps.setInt(5, Integer.parseInt(numeromotor.getText()));
            ps.setString(6, categoria.getText());
            ps.setInt(7, Integer.parseInt(idtipotransporte.getText()));
            ps.setInt(8, Integer.parseInt(idvehiculo.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas actualizar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro actualizado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");
                int result = ps.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}
