package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Menu {
    private int numeroId;
    private String nombre;
    private LocalDate fechaOferta;
    private List<Plato> platos;

    public Menu(int numeroId, String nombre, LocalDate fechaOferta) {
        setNumeroId(numeroId);
        setNombre(nombre);
        setFechaOferta(fechaOferta);
        this.platos = new ArrayList<>();
    }

    public void agregarPlato(Plato plato) {
        if (plato == null) {
            throw new IllegalArgumentException("El plato no puede ser nulo.");
        }
        if (!platos.contains(plato)) {
            platos.add(plato);
        }
    }

    public boolean contienePlato(Plato plato) {
        if (plato == null) {
            return false;
        }
        return platos.contains(plato);
    }

    public boolean contieneIngrediente(Ingrediente ingrediente) {
        if (ingrediente == null) {
            return false;
        }
        for (Plato plato : platos) {
            if (plato.contieneIngrediente(ingrediente)) {
                return true;
            }
        }
        return false;
    }

    public double calcularPrecio() {
        double total = 0;
        for (Plato plato : platos) {
            total = total + plato.getPrecio();
        }
        return total;
    }

    public int getNumeroId() {
        return numeroId;
    }

    public void setNumeroId(int numeroId) {
        if (numeroId <= 0) {
            throw new IllegalArgumentException("El numero del menu debe ser mayor que cero.");
        }
        this.numeroId = numeroId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del menu no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public LocalDate getFechaOferta() {
        return fechaOferta;
    }

    public void setFechaOferta(LocalDate fechaOferta) {
        this.fechaOferta = fechaOferta;
    }

    public List<Plato> getPlatos() {
        return new ArrayList<>(platos);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Menu otro = (Menu) obj;
        return numeroId == otro.numeroId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroId);
    }

    @Override
    public String toString() {
        return "Menu #" + numeroId + ": " + nombre + " (Oferta: " + fechaOferta + ")";
    }
}