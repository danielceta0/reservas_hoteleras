/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.*;

public class ClienteDAO {

    
    public void insertarCliente(String nombre, String documento, String telefono, String correo) {
        String sql = "INSERT INTO clientes (nombre, documento, telefono, correo) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, documento);
            stmt.setString(3, telefono);
            stmt.setString(4, correo);

            stmt.executeUpdate();
            System.out.println("✅ Cliente insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
        }
    }

    
    public void listarClientes() {
        String sql = "SELECT * FROM clientes";

        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cliente") + " - " +
                    rs.getString("nombre") + " - " +
                    rs.getString("documento") + " - " +
                    rs.getString("telefono") + " - " +
                    rs.getString("correo")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar: " + e.getMessage());
        }
    }

    
    public void actualizarCliente(int id, String nombre, String documento, String telefono, String correo) {
        String sql = "UPDATE clientes SET nombre=?, documento=?, telefono=?, correo=? WHERE id_cliente=?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, documento);
            stmt.setString(3, telefono);
            stmt.setString(4, correo);
            stmt.setInt(5, id);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Cliente actualizado.");
            } else {
                System.out.println("⚠ No existe cliente con ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        }
    }

    
    public void eliminarCliente(int id) {
        String sql = "DELETE FROM clientes WHERE id_cliente=?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Cliente eliminado.");
            } else {
                System.out.println("⚠ No existe cliente con ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        }
    }
}
