package model;

public class Persona {
    private int id;
    private String nombre;
    private String apellido;
    private String ciudad;
    private String telefono;
    private String email;

    public Persona(int id, String nombre, String apellido, String ciudad, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getNombreCompleto() {
        return this.getNombre() + " " + getApellido();
    }
}
