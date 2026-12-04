package domain.model;

public class PersonaAutorizada extends Persona {

    public PersonaAutorizada(String dni, String nombre, String direccion) {
        super(dni, nombre, direccion);
    }

    @Override
    public String obtenerTipoRol() {
        return "Persona Autorizada";
    }
}