package support;

public final class ModeloEntidades {
    private ModeloEntidades() {
    }

    public static String getDescripcion() {
        return String.join(
            System.lineSeparator(),
            "Modelo de entidades de la agenda",
            "",
            "Persona",
            "- id (PK, numerico autoincremental en memoria)",
            "- nombre",
            "- apellido",
            "- ciudad",
            "- telefono",
            "- email",
            "",
            "Empresa",
            "- id (PK, numerico autoincremental en memoria)",
            "- nombre",
            "- ciudad",
            "- cuit",
            "- contactos: List<Persona>",
            "",
            "Relacion",
            "- Una empresa puede tener cero o muchos contactos.",
            "- Cada contacto de empresa es una persona previamente registrada.",
            "",
            "Representacion textual DER",
            "+------------------+        0..* contactos        +------------------+",
            "|     EMPRESA      |------------------------------>|     PERSONA      |",
            "+------------------+                               +------------------+",
            "| id (PK)          |                               | id (PK)          |",
            "| nombre           |                               | nombre           |",
            "| ciudad           |                               | apellido         |",
            "| cuit             |                               | ciudad           |",
            "| contactos[]      |                               | telefono         |",
            "+------------------+                               | email            |",
            "                                                   +------------------+"
        );
    }
}
