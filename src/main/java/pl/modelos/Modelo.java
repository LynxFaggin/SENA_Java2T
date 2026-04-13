package pl.modelos;

public class Modelo {
    private String identificacion, nombres, apellidos, textoSexo, contrasenya;
    private int indiceSexo; // Para la columna tinyint

    public Modelo(String id, String nom, String ape, int idxSex, String txtSex, String pass) {
        this.identificacion = id;
        this.nombres = nom;
        this.apellidos = ape;
        this.indiceSexo = idxSex;
        this.textoSexo = txtSex;
        this.contrasenya = pass;
    }

    // Getters exactos para evitar errores de "cannot find symbol"
    public String getIdentificacion() { return identificacion; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public int getIndiceSexo() { return indiceSexo; }
    public String getTextoSexo() { return textoSexo; }
    public String getContrasenya() { return contrasenya; }
}