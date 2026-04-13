package pl.controladores;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;

import pl.modelos.Modelo;
import pl.persistencia.Usuarios;

public class Controlador {
    private Usuarios dao = new Usuarios();

    public boolean registrar(Modelo nuevo) {
        String contraCifrada = generarSHA256(nuevo.getContrasenya());
        
        // Creamos el modelo final con la contraseña protegida
        Modelo cifrado = new Modelo(
            nuevo.getIdentificacion(),
            nuevo.getNombres(),
            nuevo.getApellidos(),
            nuevo.getIndiceSexo(),
            nuevo.getTextoSexo(),
            contraCifrada
        );
        return dao.registrarUsuario(cifrado);
    }

    public List<Modelo> obtenerUsuarios() {
        return dao.listarUsuarios(); // Nombre exacto del método en Usuarios
    }

    private String generarSHA256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] messageDigest = md.digest(input.getBytes());
            return String.format("%064x", new BigInteger(1, messageDigest));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}