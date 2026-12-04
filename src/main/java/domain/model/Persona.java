package domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Persona {
    protected String dni;
    protected String nombre;
    protected String direccion;
    protected List<String> telefonos;

    public Persona(String dni, String nombre, String direccion) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI no puede estar vacío.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.dni = dni.trim();
        this.nombre = nombre.trim();
        this.direccion = direccion != null ? direccion.trim() : "";
        this.telefonos = new ArrayList<>();
    }

    public void agregarTelefono(String telefono) {
        if (telefono != null && !telefono.isBlank() && !this.telefonos.contains(telefono.trim())) {
            this.telefonos.add(telefono.trim());
        }
    }

    public String obtenerDatosContacto() {
        String listaTelefonos = telefonos.isEmpty() ? "Sin teléfono" : String.join(", ", telefonos);
        return nombre + " [DNI: " + dni + "] | Dir: " + direccion + " | Tel: " + listaTelefonos;
    }

    public abstract String obtenerTipoRol();

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<String> getTelefonos() {
        return Collections.unmodifiableList(telefonos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Persona persona)) return false;
        return dni.equalsIgnoreCase(persona.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " (" + obtenerTipoRol() + " - DNI: " + dni + ")";
    }
}