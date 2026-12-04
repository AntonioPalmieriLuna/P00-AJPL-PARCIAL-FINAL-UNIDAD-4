package domain.model;

public class GastoMensual {
    private int mes;
    private int anio;
    private double costoFijo;
    private int diasComidos;
    private double costoComidas;
    private ResponsablePago responsablePago;

    public GastoMensual(int mes, int anio, double costoFijo, int diasComidos,
                        double costoComidas, ResponsablePago responsablePago) {
        setMes(mes);
        setAnio(anio);
        setCostoFijo(costoFijo);
        setDiasComidos(diasComidos);
        setCostoComidas(costoComidas);
        setResponsablePago(responsablePago);
    }

    public double calcularCostoTotal() {
        return costoFijo + costoComidas;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("El mes debe estar entre 1 y 12.");
        }
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio < 2000) {
            throw new IllegalArgumentException("El anio no es valido.");
        }
        this.anio = anio;
    }

    public double getCostoFijo() {
        return costoFijo;
    }

    public void setCostoFijo(double costoFijo) {
        if (costoFijo < 0) {
            throw new IllegalArgumentException("El costo fijo no puede ser negativo.");
        }
        this.costoFijo = costoFijo;
    }

    public int getDiasComidos() {
        return diasComidos;
    }

    public void setDiasComidos(int diasComidos) {
        if (diasComidos < 0) {
            throw new IllegalArgumentException("Los dias comidos no pueden ser negativos.");
        }
        this.diasComidos = diasComidos;
    }

    public double getCostoComidas() {
        return costoComidas;
    }

    public void setCostoComidas(double costoComidas) {
        if (costoComidas < 0) {
            throw new IllegalArgumentException("El costo de comidas no puede ser negativo.");
        }
        this.costoComidas = costoComidas;
    }

    public ResponsablePago getResponsablePago() {
        return responsablePago;
    }

    public void setResponsablePago(ResponsablePago responsablePago) {
        if (responsablePago == null) {
            throw new IllegalArgumentException("El responsable de pago es obligatorio.");
        }
        this.responsablePago = responsablePago;
    }

    @Override
    public String toString() {
        return "Mes " + mes + "/" + anio
                + " | Cargo fijo: $" + costoFijo
                + " | Dias comidos: " + diasComidos + " ($" + costoComidas + ")"
                + " | Total a cobrar: $" + calcularCostoTotal()
                + " | Cuenta: " + responsablePago.getNumeroCuentaBancaria();
    }
}