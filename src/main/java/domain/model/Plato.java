package domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Plato {
    private String nombre;
    private double precio;
    private List<Ingrediente> ingredientes;

    public Plato(String nombre, double precio) {
        setNombre(nombre);
        setPrecio(precio);
        this.ingredientes = new ArrayList<>();
    }

    public void agregarIngrediente(Ingrediente ingrediente) {
        if (ingrediente == null) {
            throw new IllegalArgumentException("El ingrediente no puede ser nulo.");
        }
        if (!ingredientes.contains(ingrediente)) {
            ingredientes.add(ingrediente);
        }
    }

    public boolean contieneIngrediente(Ingrediente ingrediente) {
        if (ingrediente == null) {
            return false;
        }
        return ingredientes.contains(ingrediente);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del plato no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio del plato no puede ser negativo.");
        }
        this.precio = precio;
    }

    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(ingredientes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Plato otro = (Plato) obj;
        return nombre.equalsIgnoreCase(otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ")";
    }
}