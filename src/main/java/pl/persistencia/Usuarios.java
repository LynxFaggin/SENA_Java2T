package pl.persistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import pl.modelos.Modelo;

public class Usuarios {
    private Connection laConexion;

    public Usuarios() {
        try {
            this.laConexion = new Conexion().getConnection();
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public boolean registrarUsuario(Modelo elUsuario) {
        // SQL con las 6 columnas de tu captura
        String sql = "INSERT INTO usuario (Identificacion, Nombres, Apellidos, indiceSexo, textoSexo, Contrasenya) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = laConexion.prepareStatement(sql)) {
            ps.setString(1, elUsuario.getIdentificacion());
            ps.setString(2, elUsuario.getNombres());
            ps.setString(3, elUsuario.getApellidos());
            ps.setInt(4, elUsuario.getIndiceSexo()); // Guardamos el número
            ps.setString(5, elUsuario.getTextoSexo()); // Guardamos el texto
            ps.setString(6, elUsuario.getContrasenya());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<Modelo> listarUsuarios() {
        List<Modelo> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try (Statement st = laConexion.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Modelo(
                    rs.getString("Identificacion"),
                    rs.getString("Nombres"),
                    rs.getString("Apellidos"),
                    rs.getInt("indiceSexo"),
                    rs.getString("textoSexo"),
                    rs.getString("Contrasenya")
                ));
            }
        } catch (SQLException e) { }
        return lista;
    }
}