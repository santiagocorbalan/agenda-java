package console;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exception.AgendaException;
import exception.ValidacionException;
import model.Empresa;
import model.Persona;
import service.AgendaService;
import support.ModeloEntidades;

public class AgendaConsolaApp {
    private AgendaService agendaService;
    private Scanner scanner;

    public AgendaConsolaApp(AgendaService agendaService, Scanner scanner) {
        this.agendaService = agendaService;
        this.scanner = scanner;
    }

    public void iniciar() {
        System.out.println("====================================");
        System.out.println(" Agenda Java por Consola");
        System.out.println("====================================");

        boolean continuar = true;
        while (continuar) {
            imprimirMenu();
            String opcion = scanner.nextLine().trim();

            try {
                continuar = ejecutarOpcion(opcion);
            } catch (AgendaException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocurrio un error inesperado: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private void imprimirMenu() {
        System.out.println("Seleccione una opcion:");
        System.out.println("1. Agregar persona");
        System.out.println("2. Agregar empresa");
        System.out.println("3. Asociar persona como contacto de una empresa");
        System.out.println("4. Listar personas");
        System.out.println("5. Listar empresas");
        System.out.println("6. Buscar personas por nombre");
        System.out.println("7. Buscar personas por ciudad");
        System.out.println("8. Buscar personas por nombre y varias ciudades");
        System.out.println("9. Ver modelo de entidades");
        System.out.println("0. Salir");
        System.out.print("> ");
    }

    private boolean ejecutarOpcion(String opcion) {
        switch (opcion) {
            case "1":
                agregarPersona();
                return true;
            case "2":
                agregarEmpresa();
                return true;
            case "3":
                asociarContacto();
                return true;
            case "4":
                listarPersonas();
                return true;
            case "5":
                listarEmpresas();
                return true;
            case "6":
                buscarPersonasPorNombre();
                return true;
            case "7":
                buscarPersonasPorCiudad();
                return true;
            case "8":
                buscarPersonasPorNombreYCiudades();
                return true;
            case "9":
                mostrarModeloEntidades();
                return true;
            case "0":
                System.out.println("Saliendo de la agenda.");
                return false;
            default:
                throw new ValidacionException("La opcion ingresada no es valida.");
        }
    }

    private void agregarPersona() {
        System.out.println("Alta de persona");
        Persona persona = agendaService.agregarPersona(
            leerTexto("Nombre"),
            leerTexto("Apellido"),
            leerTexto("Ciudad"),
            leerTexto("Telefono"),
            leerTexto("Email")
        );

        System.out.println("Persona creada con ID " + persona.getId() + ".");
    }

    private void agregarEmpresa() {
        System.out.println("Alta de empresa");
        Empresa empresa = agendaService.agregarEmpresa(
            leerTexto("Nombre"),
            leerTexto("Ciudad"),
            leerTexto("CUIT")
        );

        System.out.println("Empresa creada con ID " + empresa.getId() + ".");
    }

    private void asociarContacto() {
        if (agendaService.listarEmpresas().isEmpty()) {
            System.out.println("No hay empresas cargadas. Primero debe crear una empresa.");
            return;
        }

        if (agendaService.listarPersonas().isEmpty()) {
            System.out.println("No hay personas cargadas. Primero debe crear una persona.");
            return;
        }

        System.out.println("Empresas disponibles:");
        imprimirEmpresas(agendaService.listarEmpresas());
        int empresaId = leerId("ID de la empresa");

        System.out.println("Personas disponibles:");
        imprimirPersonas(agendaService.listarPersonas());
        int personaId = leerId("ID de la persona");

        agendaService.asociarContactoAEmpresa(empresaId, personaId);
        System.out.println("Contacto asociado correctamente.");
    }

    private void listarPersonas() {
        List<Persona> personas = agendaService.listarPersonas();
        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }

        imprimirPersonas(personas);
    }

    private void listarEmpresas() {
        List<Empresa> empresas = agendaService.listarEmpresas();
        if (empresas.isEmpty()) {
            System.out.println("No hay empresas registradas.");
            return;
        }

        imprimirEmpresas(empresas);
    }

    private void buscarPersonasPorNombre() {
        String nombre = leerTexto("Nombre o apellido a buscar");
        List<Persona> resultado = agendaService.buscarPersonasPorNombre(nombre);
        mostrarResultadoPersonas("Resultado de busqueda por nombre", resultado);
    }

    private void buscarPersonasPorCiudad() {
        String ciudad = leerTexto("Ciudad a buscar");
        List<Persona> resultado = agendaService.buscarPersonasPorCiudad(ciudad);
        mostrarResultadoPersonas("Resultado de busqueda por ciudad", resultado);
    }

    private void buscarPersonasPorNombreYCiudades() {
        String nombre = leerTexto("Nombre o apellido a buscar");
        String ciudadesTexto = leerTexto("Ciudades separadas por coma");
        List<String> ciudades = parsearCiudades(ciudadesTexto);
        List<Persona> resultado = agendaService.buscarPersonasPorNombreYCiudades(nombre, ciudades);
        mostrarResultadoPersonas("Resultado de busqueda por nombre y ciudades", resultado);
    }

    private void mostrarModeloEntidades() {
        System.out.println(ModeloEntidades.getDescripcion());
    }

    private void mostrarResultadoPersonas(String titulo, List<Persona> personas) {
        System.out.println(titulo + ":");
        if (personas.isEmpty()) {
            System.out.println("No se encontraron personas para el criterio indicado.");
            return;
        }

        imprimirPersonas(personas);
    }

    private void imprimirPersonas(List<Persona> personas) {
        for (Persona persona : personas) {
            System.out.println(
                "[" + persona.getId() + "] "
                    + persona.getNombreCompleto()
                    + " | Ciudad: " + persona.getCiudad()
                    + " | Telefono: " + persona.getTelefono()
                    + " | Email: " + persona.getEmail()
            );
        }
    }

    private void imprimirEmpresas(List<Empresa> empresas) {
        for (Empresa empresa : empresas) {
            String contactos = "Sin contactos";
            if (!empresa.getContactos().isEmpty()) {
                List<String> nombres = new ArrayList<String>();
                for (Persona contacto : empresa.getContactos()) {
                    nombres.add(contacto.getNombreCompleto() + " (ID " + contacto.getId() + ")");
                }
                contactos = String.join(", ", nombres);
            }

            System.out.println(
                "[" + empresa.getId() + "] "
                    + empresa.getNombre()
                    + " | Ciudad: " + empresa.getCiudad()
                    + " | CUIT: " + empresa.getCuit()
                    + " | Contactos: " + contactos
            );
        }
    }

    private String leerTexto(String etiqueta) {
        System.out.print(etiqueta + ": ");
        return scanner.nextLine();
    }

    private int leerId(String etiqueta) {
        String valor = leerTexto(etiqueta);
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new ValidacionException("El valor ingresado para " + etiqueta + " debe ser numerico.");
        }
    }

    private List<String> parsearCiudades(String ciudadesTexto) {
        String[] partes = ciudadesTexto.split(",");
        List<String> ciudades = new ArrayList<String>();
        for (String parte : partes) {
            if (!parte.trim().isEmpty()) {
                ciudades.add(parte.trim());
            }
        }
        return ciudades;
    }
}
