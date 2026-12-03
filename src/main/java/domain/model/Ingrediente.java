package domain.model;

import java.util.Objects;

public class Ingrediente {
    private String nombre;
    private CategoriaIngrediente categoria;

    public Ingrediente(String nombre, CategoriaIngrediente categoria) {
        setNombre(nombre);
        setCategoria(categoria);
    }

    public boolean perteneceACategoria(CategoriaIngrediente categoria) {
        return this.categoria == categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del ingrediente no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public CategoriaIngrediente getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaIngrediente categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoria del ingrediente es obligatoria.");
        }
        this.categoria = categoria;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Ingrediente otro = (Ingrediente) obj;
        return nombre.equalsIgnoreCase(otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " [" + categoria + "]";
    }
}