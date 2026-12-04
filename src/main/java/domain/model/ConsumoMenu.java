package domain.model;

import java.time.LocalDate;

public class ConsumoMenu {
    private LocalDate fecha;
    private Menu menu;

    public ConsumoMenu(LocalDate fecha, Menu menu) {
        setFecha(fecha);
        setMenu(menu);
    }

    public boolean correspondeAMes(int mes, int anio) {
        return fecha.getMonthValue() == mes && fecha.getYear() == anio;
    }

    public boolean contienePlato(Plato plato) {
        return menu.contienePlato(plato);
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha del consumo es obligatoria.");
        }
        this.fecha = fecha;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("El menu consumido no puede ser nulo.");
        }
        this.menu = menu;
    }

    @Override
    public String toString() {
        return fecha + " -> " + menu.getNombre();
    }
}