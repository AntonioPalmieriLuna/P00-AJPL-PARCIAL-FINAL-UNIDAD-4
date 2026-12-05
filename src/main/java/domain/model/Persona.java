package domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Persona {
    protected String dni;
    protected String nombre;
    protected String direccion;
    protected List<String> telefonos;

    public Persona(String dni, String nombre, String direccion) {
        setDni(dni);
        setNombre(nombre);
        setDireccion(direccion);
        this.telefonos = new ArrayList<>();
    }

    public void agregarTelefono(String telefono) {
        if (telefono != null && !telefono.trim().isEmpty()) {
            String limpio = telefono.trim();
            if (!telefonos.contains(limpio)) {
                telefonos.add(limpio);
            }
        }
    }

    public String obtenerDatosContacto() {
        String textoTelefonos = "Sin telefono registrado";
        if (!telefonos.isEmpty()) {
            textoTelefonos = String.join(", ", telefonos);
        }
        return nombre + " (DNI: " + dni + ") - Dir: " + direccion + " - Tel: " + textoTelefonos;
    }

    // Metodo polimorfico que cada subclase define segun su rol en la guarderia
    public abstract String obtenerTipoRol();

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            throw new IllegalArgumentException("El DNI no puede estar vacio.");
        }
        this.dni = dni.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            this.direccion = "Sin direccion";
        } else {
            this.direccion = direccion.trim();
        }
    }

    public List<String> getTelefonos() {
        return new ArrayList<>(telefonos);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Persona otra = (Persona) obj;
        return dni.equalsIgnoreCase(otra.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " [" + obtenerTipoRol() + " - DNI: " + dni + "]";
    }
}