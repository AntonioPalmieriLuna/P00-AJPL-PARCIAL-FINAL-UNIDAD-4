package domain.model;

public class ResponsablePago extends Persona {
    private String numeroCuentaBancaria;

    public ResponsablePago(String dni, String nombre, String direccion, String numeroCuentaBancaria) {
        super(dni, nombre, direccion);
        if (numeroCuentaBancaria == null || numeroCuentaBancaria.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta bancaria es obligatorio.");
        }
        this.numeroCuentaBancaria = numeroCuentaBancaria.trim();
    }

    @Override
    public String obtenerTipoRol() {
        return "Responsable de Pago";
    }

    public String getNumeroCuentaBancaria() {
        return numeroCuentaBancaria;
    }

    public void setNumeroCuentaBancaria(String numeroCuentaBancaria) {
        if (numeroCuentaBancaria == null || numeroCuentaBancaria.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta bancaria no puede estar vacío.");
        }
        this.numeroCuentaBancaria = numeroCuentaBancaria.trim();
    }
}