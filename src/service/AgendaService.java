package service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import exception.EntidadNoEncontradaException;
import exception.RelacionDuplicadaException;
import exception.ValidacionException;
import model.Empresa;
import model.Persona;

public class AgendaService {
    private Map<Integer, Persona> personas;
    private Map<Integer, Empresa> empresas;
    private int proximoIdPersona;
    private int proximoIdEmpresa;

    public AgendaService() {
        this.personas = new LinkedHashMap<Integer, Persona>();
        this.empresas = new LinkedHashMap<Integer, Empresa>();
        this.proximoIdPersona = 1;
        this.proximoIdEmpresa = 1;
    }

    public Persona agregarPersona(String nombre, String apellido, String ciudad, String telefono, String email) {
        String nombreNormalizado = normalizarCampoObligatorio(nombre, "nombre");
        String apellidoNormalizado = normalizarCampoObligatorio(apellido, "apellido");
        String ciudadNormalizada = normalizarCampoObligatorio(ciudad, "ciudad");
        String telefonoNormalizado = normalizarCampoObligatorio(telefono, "telefono");
        String emailNormalizado = normalizarCampoObligatorio(email, "email");

        Persona persona = new Persona(
            proximoIdPersona++,
            nombreNormalizado,
            apellidoNormalizado,
            ciudadNormalizada,
            telefonoNormalizado,
            emailNormalizado
        );

        personas.put(persona.getId(), persona);
        return persona;
    }

    public Empresa agregarEmpresa(String nombre, String ciudad, String cuit) {
        String nombreNormalizado = normalizarCampoObligatorio(nombre, "nombre");
        String ciudadNormalizada = normalizarCampoObligatorio(ciudad, "ciudad");
        String cuitNormalizado = normalizarCampoObligatorio(cuit, "CUIT");

        Empresa empresa = new Empresa(proximoIdEmpresa++, nombreNormalizado, ciudadNormalizada, cuitNormalizado);
        empresas.put(empresa.getId(), empresa);
        return empresa;
    }

    public void asociarContactoAEmpresa(int empresaId, int personaId) {
        Empresa empresa = obtenerEmpresa(empresaId);
        Persona persona = obtenerPersona(personaId);

        if (empresa.tieneContacto(personaId)) {
            throw new RelacionDuplicadaException("La persona indicada ya esta asociada como contacto de la empresa.");
        }

        empresa.agregarContacto(persona);
    }

    public List<Persona> listarPersonas() {
        return new ArrayList<Persona>(personas.values());
    }

    public List<Empresa> listarEmpresas() {
        return new ArrayList<Empresa>(empresas.values());
    }

    public List<Persona> buscarPersonasPorNombre(String nombre) {
        String nombreNormalizado = normalizarCampoObligatorio(nombre, "nombre");
        String criterio = nombreNormalizado.toLowerCase();
        List<Persona> resultado = new ArrayList<Persona>();

        for (Persona persona : personas.values()) {
            if (persona.getNombreCompleto().toLowerCase().contains(criterio)) {
                resultado.add(persona);
            }
        }

        return resultado;
    }

    public List<Persona> buscarPersonasPorCiudad(String ciudad) {
        String ciudadNormalizada = normalizarCampoObligatorio(ciudad, "ciudad");
        String criterio = ciudadNormalizada.toLowerCase();
        List<Persona> resultado = new ArrayList<Persona>();

        for (Persona persona : personas.values()) {
            if (persona.getCiudad().toLowerCase().equals(criterio)) {
                resultado.add(persona);
            }
        }

        return resultado;
    }

    public List<Persona> buscarPersonasPorNombreYCiudades(String nombre, List<String> ciudades) {
        String nombreNormalizado = normalizarCampoObligatorio(nombre, "nombre");
        Set<String> ciudadesNormalizadas = normalizarCiudades(ciudades);
        String criterioNombre = nombreNormalizado.toLowerCase();
        List<Persona> resultado = new ArrayList<Persona>();

        for (Persona persona : personas.values()) {
            String nombrePersona = persona.getNombreCompleto().toLowerCase();
            String ciudadPersona = persona.getCiudad().toLowerCase();

            if (nombrePersona.contains(criterioNombre) && ciudadesNormalizadas.contains(ciudadPersona)) {
                resultado.add(persona);
            }
        }

        return resultado;
    }

    private Persona obtenerPersona(int personaId) {
        Persona persona = personas.get(personaId);
        if (persona == null) {
            throw new EntidadNoEncontradaException("No existe una persona con ID " + personaId + ".");
        }
        return persona;
    }

    private Empresa obtenerEmpresa(int empresaId) {
        Empresa empresa = empresas.get(empresaId);
        if (empresa == null) {
            throw new EntidadNoEncontradaException("No existe una empresa con ID " + empresaId + ".");
        }
        return empresa;
    }

    private String normalizarCampoObligatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidacionException("El campo " + campo + " es obligatorio.");
        }
        return valor.trim();
    }

    private Set<String> normalizarCiudades(List<String> ciudades) {
        if (ciudades == null || ciudades.isEmpty()) {
            throw new ValidacionException("Debe indicar al menos una ciudad.");
        }

        Set<String> ciudadesNormalizadas = new LinkedHashSet<String>();
        for (String ciudad : ciudades) {
            if (ciudad != null && !ciudad.trim().isEmpty()) {
                ciudadesNormalizadas.add(ciudad.trim().toLowerCase());
            }
        }

        if (ciudadesNormalizadas.isEmpty()) {
            throw new ValidacionException("Debe indicar al menos una ciudad valida.");
        }

        return ciudadesNormalizadas;
    }
}
