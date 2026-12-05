package domain.model;

public class ResponsablePago extends Persona {
    private String numeroCuentaBancaria;

    public ResponsablePago(String dni, String nombre, String direccion, String numeroCuentaBancaria) {
        super(dni, nombre, direccion);
        setNumeroCuentaBancaria(numeroCuentaBancaria);
    }

    @Override
    public String obtenerTipoRol() {
        return "Responsable de Pago";
    }

    public String getNumeroCuentaBancaria() {
        return numeroCuentaBancaria;
    }

    public void setNumeroCuentaBancaria(String numeroCuentaBancaria) {
        if (numeroCuentaBancaria == null || numeroCuentaBancaria.trim().isEmpty()) {
            throw new IllegalArgumentException("El numero de cuenta bancaria es obligatorio.");
        }
        this.numeroCuentaBancaria = numeroCuentaBancaria.trim();
    }
}