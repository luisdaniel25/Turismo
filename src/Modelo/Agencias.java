package Modelo;

import Controlador.Conexion;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Font;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Agencias {

    private int idagencia;
    private String nombres;
    private String direccion;
    private String correo;
    private String telefono;
    private String web;
    private int idcompania;

    // Getters y Setters
    public int getIdagencia() {
        return idagencia;
    }

    public void setIdagencia(int idagencia) {
        this.idagencia = idagencia;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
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

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public int getIdcompania() {
        return idcompania;
    }

    public void setIdcompania(int idcompania) {
        this.idcompania = idcompania;
    }

    // ==============================
    // CREATE
    // ==============================
    public void Create(JTextField nombre, JTextField direccion, JTextField correo,
            JTextField telefono, JTextField web, JTextField idcompania) {

        String query = "INSERT INTO tblagencias (nombre, direccion, correo, telefono, web, idcompania) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, nombre.getText());
            ps.setString(2, direccion.getText());
            ps.setString(3, correo.getText());
            ps.setString(4, telefono.getText());
            ps.setString(5, web.getText());
            ps.setInt(6, Integer.parseInt(idcompania.getText()));

            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "✅ Agencia registrada exitosamente.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al insertar agencia: " + e.getMessage());
        }
    }

    // ==============================
    // READ (con búsqueda opcional)
    // ==============================
    public void read(JTable tablaAgencias, String busqueda) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID agencia");
        modelo.addColumn("Nombre");
        modelo.addColumn("Direccion");
        modelo.addColumn("Correo");
        modelo.addColumn("Telefono");
        modelo.addColumn("Web");
        modelo.addColumn("ID compañia");

        tablaAgencias.setModel(modelo);

        String query = "SELECT * FROM tblagencias WHERE nombre LIKE ?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + busqueda.trim() + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("idagencia"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("correo"),
                    rs.getString("telefono"),
                    rs.getString("web"),
                    rs.getInt("idcompania")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al cargar agencias: " + e.getMessage());
        }
    }

    // ==============================
    // SELECCIONAR FILA
    // ==============================
    public void Seleccionar(JTable tableagencia, JTextField idagencia, JTextField nombre,
            JTextField direccion, JTextField correo, JTextField telefono,
            JTextField web, JTextField idcompania) {

        try {
            int fila = tableagencia.getSelectedRow();
            if (fila >= 0) {
                idagencia.setText(tableagencia.getValueAt(fila, 0).toString());
                nombre.setText(tableagencia.getValueAt(fila, 1).toString());
                direccion.setText(tableagencia.getValueAt(fila, 2).toString());
                correo.setText(tableagencia.getValueAt(fila, 3).toString());
                telefono.setText(tableagencia.getValueAt(fila, 4).toString());
                web.setText(tableagencia.getValueAt(fila, 5).toString());
                idcompania.setText(tableagencia.getValueAt(fila, 6).toString());
            } else {
                JOptionPane.showMessageDialog(null, "⚠️ Debes seleccionar una fila.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error de selección: " + e.getMessage());
        }
    }

    // ==============================
    // UPDATE
    // ==============================
    public void update(JTextField idagencia, JTextField nombre, JTextField direccion,
            JTextField correo, JTextField telefono, JTextField web, JTextField idcompania) {

        String query = "UPDATE tblagencias SET nombre=?, direccion=?, correo=?, telefono=?, web=?, idcompania=? WHERE idagencia=?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, nombre.getText());
            ps.setString(2, direccion.getText());
            ps.setString(3, correo.getText());
            ps.setString(4, telefono.getText());
            ps.setString(5, web.getText());
            ps.setInt(6, Integer.parseInt(idcompania.getText()));
            ps.setInt(7, Integer.parseInt(idagencia.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Deseas actualizar el registro?");
            if (respuesta == JOptionPane.OK_OPTION) {
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "✅ Registro actualizado correctamente.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al actualizar: " + e.getMessage());
        }
    }

    // ==============================
    // DELETE
    // ==============================
    public void delete(JTextField idagencia) {
        String query = "DELETE FROM tblagencias WHERE idagencia=?";

        try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, Integer.parseInt(idagencia.getText()));

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Deseas eliminar el registro?");
            if (respuesta == JOptionPane.OK_OPTION) {
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "✅ Registro eliminado correctamente.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al eliminar: " + e.getMessage());
        }
    }
    // ==============================
// REPORTE PDF
// ==============================

    public void generarReportePDF() {
        Document documento = new Document();

        try {
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta + "/Desktop/Reporte_Agencias.pdf"));
            documento.open();

            // Título
            Paragraph titulo = new Paragraph("📄 Reporte de Agencias\n\n",
                    FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.BLUE));
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            // Crear tabla PDF con 7 columnas (igual a tu tabla)
            PdfPTable tabla = new PdfPTable(7);
            tabla.addCell("ID Agencia");
            tabla.addCell("Nombre");
            tabla.addCell("Dirección");
            tabla.addCell("Correo");
            tabla.addCell("Teléfono");
            tabla.addCell("Web");
            tabla.addCell("ID Compañía");

            // Obtener datos de la BD
            String query = "SELECT * FROM tblagencias";
            try (Connection con = Conexion.conectarBD(); PreparedStatement ps = con.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    tabla.addCell(rs.getString("idagencia"));
                    tabla.addCell(rs.getString("nombre"));
                    tabla.addCell(rs.getString("direccion"));
                    tabla.addCell(rs.getString("correo"));
                    tabla.addCell(rs.getString("telefono"));
                    tabla.addCell(rs.getString("web"));
                    tabla.addCell(rs.getString("idcompania"));
                }
                documento.add(tabla);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "❌ Error al obtener agencias: " + e.getMessage());
            }

            documento.close();
            JOptionPane.showMessageDialog(null, "✅ Reporte de Agencias creado en el Escritorio.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error al generar PDF: " + e.getMessage());
        }
    }

}
