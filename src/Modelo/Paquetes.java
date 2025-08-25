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

public class Paquetes {

    public int codigo;
    public int iddestino;
    public int idorigen;
    public String fechaVenta;
    public String fechaEjecucion;
    public String horaVenta;
    public String horaSalida;
    public String observacion;
    public int idcliente;
    public int idagencia;
    public int idpromotor;
    public int idvehiculo;
    public int idmedio;
    public double precio;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getIddestino() {
        return iddestino;
    }

    public void setIddestino(int iddestino) {
        this.iddestino = iddestino;
    }

    public int getIdorigen() {
        return idorigen;
    }

    public void setIdorigen(int idorigen) {
        this.idorigen = idorigen;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public String getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(String fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public String getHoraVenta() {
        return horaVenta;
    }

    public void setHoraVenta(String horaVenta) {
        this.horaVenta = horaVenta;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(int idcliente) {
        this.idcliente = idcliente;
    }

    public int getIdagencia() {
        return idagencia;
    }

    public void setIdagencia(int idagencia) {
        this.idagencia = idagencia;
    }

    public int getIdpromotor() {
        return idpromotor;
    }

    public void setIdpromotor(int idpromotor) {
        this.idpromotor = idpromotor;
    }

    public int getIdvehiculo() {
        return idvehiculo;
    }

    public void setIdvehiculo(int idvehiculo) {
        this.idvehiculo = idvehiculo;
    }

    public int getIdmedio() {
        return idmedio;
    }

    public void setIdmedio(int idmedio) {
        this.idmedio = idmedio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void create(JTextField iddestino, JTextField idorigen, JTextField fechaventa, JTextField fechaejecucion, JTextField horaventa, JTextField horasalida, JTextField observacion, JTextField idcliente, JTextField idagencia, JTextField idpromotor, JTextField idvehiculo, JTextField idmedio, JTextField precio) {
        {
            String query = "insert into tblpaquetes (iddestino, idorigen, fechaventa, fechaejecucion, horaventa, horasalida, observacion, idcliente, idagencia, idpromotor , idvehiculo, idmedio, precio) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?)";

            try {
                Connection con = Conexion.conectarBD();
                PreparedStatement ps = con.prepareCall(query);
                ps.setInt(1, Integer.parseInt(iddestino.getText()));
                ps.setInt(2, Integer.parseInt(idorigen.getText()));
                ps.setString(3, fechaventa.getText());
                ps.setString(4, fechaejecucion.getText());
                ps.setString(5, horaventa.getText());
                ps.setString(6, horasalida.getText());
                ps.setString(7, observacion.getText());
                ps.setInt(8, Integer.parseInt(idcliente.getText()));
                ps.setInt(9, Integer.parseInt(idagencia.getText()));
                ps.setInt(10, Integer.parseInt(idpromotor.getText()));
                ps.setInt(11, Integer.parseInt(idvehiculo.getText()));
                ps.setInt(12, Integer.parseInt(idmedio.getText()));
                ps.setDouble(13, Double.parseDouble(precio.getText()));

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

    public void read(JTable paramtablapaquetes) {

        //conexion a la base de datos
        Conexion objeto = new Conexion();

        //tabla instanciamiento
        DefaultTableModel modelo = new DefaultTableModel();

        // ordenar la tabla 
        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<TableModel>(modelo);
        paramtablapaquetes.setRowSorter(ordenarTabla);

        //agregamos las columnas a la tabla
        modelo.addColumn("Codigo");
        modelo.addColumn("ID destino");
        modelo.addColumn("ID origen");
        modelo.addColumn("Fecha_Venta");
        modelo.addColumn("Fecha_Ejecucion");
        modelo.addColumn("Hora_Venta");
        modelo.addColumn("Hora_Salida");
        modelo.addColumn("Observacion");
        modelo.addColumn("ID Cliente");
        modelo.addColumn("ID Agencia");
        modelo.addColumn("ID Promotor");
        modelo.addColumn("ID Vehiculo");
        modelo.addColumn("ID Medio");
        modelo.addColumn("Precio");

        //Insertamos modelo creado
        paramtablapaquetes.setModel(modelo);

        //seleccion de la tabla
        String query = "select * from tblpaquetes;";

        //Creacion de vector para llenar informacion
        // longitud por la cantidad de parametros
        String[] datos = new String[14];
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
                datos[12] = rs.getString(13);
                datos[13] = rs.getString(14);

                //agregamos los datos
                modelo.addRow(datos);
            }
            //Incorporamos este modelo recorrido
            paramtablapaquetes.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo mostrar los registros");

        }
    }

    public void seleccionar(JTable tablepaquetes, JTextField id, JTextField iddestino, JTextField idorigen, JTextField fechaventa, JTextField fechaejecucion, JTextField horaventa, JTextField horasalida, JTextField observacion, JTextField idcliente, JTextField idagencia, JTextField idpromotor, JTextField idvehiculo, JTextField idmedio, JTextField precio) {

        try {

            int fila = tablepaquetes.getSelectedRow();
//            Condicional para contar los mayores a 0
            if (fila >= 0) {
                //recorre de fila en fila
                id.setText(tablepaquetes.getValueAt(fila, 0).toString());
                iddestino.setText(tablepaquetes.getValueAt(fila, 1).toString());
                idorigen.setText(tablepaquetes.getValueAt(fila, 2).toString());
                fechaventa.setText(tablepaquetes.getValueAt(fila, 3).toString());
                fechaejecucion.setText(tablepaquetes.getValueAt(fila, 4).toString());
                horaventa.setText(tablepaquetes.getValueAt(fila, 5).toString());
                horasalida.setText(tablepaquetes.getValueAt(fila, 6).toString());
                observacion.setText(tablepaquetes.getValueAt(fila, 7).toString());
                idcliente.setText(tablepaquetes.getValueAt(fila, 8).toString());
                idagencia.setText(tablepaquetes.getValueAt(fila, 9).toString());
                idpromotor.setText(tablepaquetes.getValueAt(fila, 10).toString());
                idvehiculo.setText(tablepaquetes.getValueAt(fila, 11).toString());
                idmedio.setText(tablepaquetes.getValueAt(fila, 12).toString());
                precio.setText(tablepaquetes.getValueAt(fila, 13).toString());
            } else {
                JOptionPane.showMessageDialog(null, "Fila no seleccionada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de seleccion " + e.getMessage());
        }
    }

    public void delete(JTextField codigo) {
        try {
            // Establecer el ID del cliente a eliminar
            setCodigo(Integer.parseInt(codigo.getText()));

            // Consulta para eliminar el registro desde la tabla tblclientes
            String query = "delete from tblpaquetes where codigo = ?";

            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            // Establecer el parámetro de eliminación (índice 1)
            ps.setInt(1, getCodigo());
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

    public void update(JTextField codigo, JTextField iddestino, JTextField idorigen, JTextField fechaventa, JTextField fechaejecucion, JTextField horaventa, JTextField horasalida, JTextField observacion, JTextField idcliente, JTextField idagencia, JTextField idpromotor, JTextField idvehiculo, JTextField idmedio, JTextField precio) {
        try {

            // Establecer los valores desde los campos de texto
            setCodigo(Integer.parseInt(codigo.getText()));
            setIddestino(Integer.parseInt(iddestino.getText()));
            setIdorigen(Integer.parseInt(idorigen.getText()));
            setFechaVenta(fechaventa.getText());
            setFechaEjecucion(fechaejecucion.getText());
            setHoraVenta(horaventa.getText());
            setHoraSalida(horasalida.getText());
            setObservacion(observacion.getText());
            setIdcliente(Integer.parseInt(idcliente.getText()));
            setIdagencia(Integer.parseInt(idagencia.getText()));
            setIdpromotor(Integer.parseInt(idpromotor.getText()));
            setIdvehiculo(Integer.parseInt(idvehiculo.getText()));
            setIdmedio(Integer.parseInt(idmedio.getText()));
            setPrecio(Double.parseDouble(precio.getText()));

            String query = "UPDATE tblpaquetes SET iddestino = ?, idorigen = ?, fechaventa = ?, fechaejecucion = ?, horaventa = ?, horasalida = ?, observacion = ?, idcliente = ?, idagencia = ?, idpromotor = ?, idvehiculo = ?, idmedio = ?, precio = ? WHERE codigo = ?";

            PreparedStatement ps = Conexion.conectarBD().prepareStatement(query);

            ps.setInt(1, getIddestino());
            ps.setInt(2, getIdorigen());
            ps.setString(3, getFechaVenta());
            ps.setString(4, getFechaEjecucion());
            ps.setString(5, getHoraVenta());
            ps.setString(6, getHoraSalida());
            ps.setString(7, getObservacion());
            ps.setInt(8, getIdcliente());
            ps.setInt(9, getIdagencia());
            ps.setInt(10, getIdpromotor());
            ps.setInt(11, getIdvehiculo());
            ps.setInt(12, getIdmedio());
            ps.setDouble(13, getPrecio());
            ps.setInt(14, getCodigo());

            int respuesta = JOptionPane.showConfirmDialog(null, "Deseas actualizar el registro ?");

            if (respuesta == JOptionPane.OK_OPTION) {
                ps.execute();
                JOptionPane.showConfirmDialog(null, "Registro  actualzado");
            } else if (respuesta == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "Operacion Cancelada");

            }

            // Ejecutar la actualización
            int result = ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());

        }
    }

}
