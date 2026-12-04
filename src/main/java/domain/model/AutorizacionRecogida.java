package domain.model;

public class AutorizacionRecogida {
    private Persona persona;
    private String relacion;
    private boolean esFamiliar;

    public AutorizacionRecogida(Persona persona, String relacion, boolean esFamiliar) {
        setPersona(persona);
        setRelacion(relacion);
        this.esFamiliar = esFamiliar;
    }

    public boolean esDeFamiliar() {
        return esFamiliar;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        if (persona == null) {
            throw new IllegalArgumentException("La persona autorizada no puede ser nula.");
        }
        this.persona = persona;
    }

    public String getRelacion() {
        return relacion;
    }

    public void setRelacion(String relacion) {
        if (relacion == null || relacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La relacion con el nino es obligatoria.");
        }
        this.relacion = relacion.trim();
    }

    public void setEsFamiliar(boolean esFamiliar) {
        this.esFamiliar = esFamiliar;
    }

    @Override
    public String toString() {
        String tipo = esFamiliar ? "Familiar" : "No familiar";
        return persona.getNombre() + " - Relacion: " + relacion + " (" + tipo + ")";
    }
}