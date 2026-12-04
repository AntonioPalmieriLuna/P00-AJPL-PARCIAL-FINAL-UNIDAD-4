package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Nino {
    private String numeroMatricula;
    private String nombre;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaIngreso;
    private LocalDate fechaBaja;
    private String relacionResponsablePago;
    private ResponsablePago responsablePago;
    private List<Ingrediente> alergias;
    private List<AutorizacionRecogida> autorizaciones;
    private List<ConsumoMenu> consumos;
    private List<GastoMensual> gastosMensuales;

    public Nino(String numeroMatricula, String nombre, String direccion,
                LocalDate fechaNacimiento, LocalDate fechaIngreso,
                ResponsablePago responsablePago, String relacionResponsablePago) {
        setNumeroMatricula(numeroMatricula);
        setNombre(nombre);
        setDireccion(direccion);
        setFechaNacimiento(fechaNacimiento);
        setFechaIngreso(fechaIngreso);
        setResponsablePago(responsablePago);
        setRelacionResponsablePago(relacionResponsablePago);
        this.fechaBaja = null;
        this.alergias = new ArrayList<>();
        this.autorizaciones = new ArrayList<>();
        this.consumos = new ArrayList<>();
        this.gastosMensuales = new ArrayList<>();
    }

    public void darDeBaja(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de baja no puede ser nula.");
        }
        if (fechaIngreso != null && fecha.isBefore(fechaIngreso)) {
            throw new IllegalArgumentException("La fecha de baja no puede ser anterior a la fecha de ingreso.");
        }
        this.fechaBaja = fecha;
    }

    public boolean estaActivo() {
        return fechaBaja == null;
    }

    public void agregarAlergia(Ingrediente ingrediente) {
        if (ingrediente == null) {
            throw new IllegalArgumentException("El ingrediente no puede ser nulo.");
        }
        if (!alergias.contains(ingrediente)) {
            alergias.add(ingrediente);
        }
    }

    public boolean tieneAlergias() {
        return !alergias.isEmpty();
    }

    public boolean esAlergicoA(Ingrediente ingrediente) {
        if (ingrediente == null) {
            return false;
        }
        return alergias.contains(ingrediente);
    }

    public boolean puedeConsumirPlato(Plato plato) {
        if (plato == null) {
            return false;
        }
        for (Ingrediente alergia : alergias) {
            if (plato.contieneIngrediente(alergia)) {
                return false;
            }
        }
        return true;
    }

    public boolean puedeConsumirMenu(Menu menu) {
        if (menu == null) {
            return false;
        }
        for (Ingrediente alergia : alergias) {
            if (menu.contieneIngrediente(alergia)) {
                return false;
            }
        }
        return true;
    }

    public AutorizacionRecogida agregarAutorizacion(Persona persona, String relacion, boolean esFamiliar) {
        AutorizacionRecogida nueva = new AutorizacionRecogida(persona, relacion, esFamiliar);
        autorizaciones.add(nueva);
        return nueva;
    }

    public ConsumoMenu registrarConsumo(LocalDate fecha, Menu menu) {
        if (!estaActivo()) {
            throw new IllegalStateException("No se puede registrar consumo a un niño dado de baja.");
        }
        if (!puedeConsumirMenu(menu)) {
            throw new IllegalArgumentException("Alerta de alergia: " + nombre + " no puede consumir el menu " + menu.getNombre());
        }
        ConsumoMenu consumo = new ConsumoMenu(fecha, menu);
        consumos.add(consumo);
        return consumo;
    }

    public LocalDate obtenerFechaUltimaComida() {
        LocalDate ultimaFecha = null;
        for (ConsumoMenu consumo : consumos) {
            if (ultimaFecha == null || consumo.getFecha().isAfter(ultimaFecha)) {
                ultimaFecha = consumo.getFecha();
            }
        }
        return ultimaFecha;
    }

    public int contarDiasComidos(int mes, int anio) {
        List<LocalDate> diasUnicos = new ArrayList<>();
        for (ConsumoMenu consumo : consumos) {
            if (consumo.correspondeAMes(mes, anio)) {
                LocalDate fechaConsumo = consumo.getFecha();
                if (!diasUnicos.contains(fechaConsumo)) {
                    diasUnicos.add(fechaConsumo);
                }
            }
        }
        return diasUnicos.size();
    }

    public GastoMensual generarGastoMensual(int mes, int anio, double costoFijo, double costoDiarioComida) {
        int diasComidos = contarDiasComidos(mes, anio);
        double costoComidas = diasComidos * costoDiarioComida;
        GastoMensual gasto = new GastoMensual(mes, anio, costoFijo, diasComidos, costoComidas, responsablePago);
        gastosMensuales.add(gasto);
        return gasto;
    }

    public String getNumeroMatricula() {
        return numeroMatricula;
    }

    public void setNumeroMatricula(String numeroMatricula) {
        if (numeroMatricula == null || numeroMatricula.trim().isEmpty()) {
            throw new IllegalArgumentException("El numero de matricula es obligatorio.");
        }
        this.numeroMatricula = numeroMatricula.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del niño es obligatorio.");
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

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public String getRelacionResponsablePago() {
        return relacionResponsablePago;
    }

    public void setRelacionResponsablePago(String relacionResponsablePago) {
        if (relacionResponsablePago == null || relacionResponsablePago.trim().isEmpty()) {
            this.relacionResponsablePago = "No especificada";
        } else {
            this.relacionResponsablePago = relacionResponsablePago.trim();
        }
    }

    public ResponsablePago getResponsablePago() {
        return responsablePago;
    }

    public void setResponsablePago(ResponsablePago responsablePago) {
        if (responsablePago == null) {
            throw new IllegalArgumentException("El niño debe tener un responsable de pago asignado.");
        }
        this.responsablePago = responsablePago;
    }

    public List<Ingrediente> getAlergias() {
        return new ArrayList<>(alergias);
    }

    public List<AutorizacionRecogida> getAutorizaciones() {
        return new ArrayList<>(autorizaciones);
    }

    public List<ConsumoMenu> getConsumos() {
        return new ArrayList<>(consumos);
    }

    public List<GastoMensual> getGastosMensuales() {
        return new ArrayList<>(gastosMensuales);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Nino otro = (Nino) obj;
        return numeroMatricula.equalsIgnoreCase(otro.numeroMatricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroMatricula.toLowerCase());
    }

    @Override
    public String toString() {
        String estado = estaActivo() ? "Activo" : "Baja: " + fechaBaja;
        return "[" + numeroMatricula + "] " + nombre + " (" + estado + ")";
    }
}