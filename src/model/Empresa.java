package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Empresa {
    private int id;
    private String nombre;
    private String ciudad;
    private String cuit;
    private List<Persona> contactos;

    public Empresa(int id, String nombre, String ciudad, String cuit) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.cuit = cuit;
        this.contactos = new ArrayList<Persona>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getCuit() {
        return cuit;
    }

    public List<Persona> getContactos() {
        return contactos;
    }

    public boolean tieneContacto(int personaId) {
        for (Persona contacto : contactos) {
            if (contacto.getId() == personaId) {
                return true;
            }
        }
        return false;
    }

    public void agregarContacto(Persona persona) {
        contactos.add(persona);
    }
}
