package domain.model;

import java.util.ArrayList;
import java.util.List;

public class Guarderia {
    private String nombre;
    private String direccion;
    private String telefono;
    private double costoFijoMensual;
    private double costoDiarioComida;
    private List<Nino> ninos;
    private List<Persona> personas;
    private List<Menu> menus;
    private List<Plato> platos;
    private List<Ingrediente> ingredientes;

    public Guarderia(String nombre, String direccion, String telefono,
                     double costoFijoMensual, double costoDiarioComida) {
        setNombre(nombre);
        setDireccion(direccion);
        setTelefono(telefono);
        setCostoFijoMensual(costoFijoMensual);
        setCostoDiarioComida(costoDiarioComida);
        this.ninos = new ArrayList<>();
        this.personas = new ArrayList<>();
        this.menus = new ArrayList<>();
        this.platos = new ArrayList<>();
        this.ingredientes = new ArrayList<>();
    }

    public void registrarNino(Nino nino) {
        if (nino == null) {
            throw new IllegalArgumentException("El niño no puede ser nulo.");
        }
        if (buscarNinoPorMatricula(nino.getNumeroMatricula()) != null) {
            throw new IllegalArgumentException("Ya existe un niño registrado con la matricula " + nino.getNumeroMatricula());
        }
        ninos.add(nino);
        registrarPersona(nino.getResponsablePago());
    }

    public void registrarPersona(Persona persona) {
        if (persona != null && !personas.contains(persona)) {
            personas.add(persona);
        }
    }

    public void registrarIngrediente(Ingrediente ingrediente) {
        if (ingrediente != null && !ingredientes.contains(ingrediente)) {
            ingredientes.add(ingrediente);
        }
    }

    public void registrarPlato(Plato plato) {
        if (plato != null && !platos.contains(plato)) {
            platos.add(plato);
            for (Ingrediente ing : plato.getIngredientes()) {
                registrarIngrediente(ing);
            }
        }
    }

    public void registrarMenu(Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("El menu no puede ser nulo.");
        }
        if (buscarMenuPorNumero(menu.getNumeroId()) != null) {
            throw new IllegalArgumentException("Ya existe un menu con el numero " + menu.getNumeroId());
        }
        menus.add(menu);
        for (Plato plato : menu.getPlatos()) {
            registrarPlato(plato);
        }
    }

    public Nino buscarNinoPorMatricula(String numeroMatricula) {
        if (numeroMatricula == null || numeroMatricula.trim().isEmpty()) {
            return null;
        }
        String buscada = numeroMatricula.trim();
        for (Nino nino : ninos) {
            if (nino.getNumeroMatricula().equalsIgnoreCase(buscada)) {
                return nino;
            }
        }
        return null;
    }

    public Menu buscarMenuPorNumero(int numeroId) {
        for (Menu menu : menus) {
            if (menu.getNumeroId() == numeroId) {
                return menu;
            }
        }
        return null;
    }

    public List<Nino> listarNinosActivos() {
        List<Nino> activos = new ArrayList<>();
        for (Nino nino : ninos) {
            if (nino.estaActivo()) {
                activos.add(nino);
            }
        }
        return activos;
    }

    public List<Nino> listarNinosConAlergias() {
        List<Nino> conAlergias = new ArrayList<>();
        for (Nino nino : ninos) {
            if (nino.tieneAlergias()) {
                conAlergias.add(nino);
            }
        }
        return conAlergias;
    }

    public List<Persona> listarPersonasAutorizadas() {
        List<Persona> autorizadas = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona instanceof PersonaAutorizada) {
                autorizadas.add(persona);
            }
        }
        for (Nino nino : ninos) {
            for (AutorizacionRecogida aut : nino.getAutorizaciones()) {
                if (!autorizadas.contains(aut.getPersona())) {
                    autorizadas.add(aut.getPersona());
                }
            }
        }
        return autorizadas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la guarderia es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public double getCostoFijoMensual() {
        return costoFijoMensual;
    }

    public void setCostoFijoMensual(double costoFijoMensual) {
        if (costoFijoMensual < 0) {
            throw new IllegalArgumentException("El costo fijo mensual no puede ser negativo.");
        }
        this.costoFijoMensual = costoFijoMensual;
    }

    public double getCostoDiarioComida() {
        return costoDiarioComida;
    }

    public void setCostoDiarioComida(double costoDiarioComida) {
        if (costoDiarioComida < 0) {
            throw new IllegalArgumentException("El costo diario de comida no puede ser negativo.");
        }
        this.costoDiarioComida = costoDiarioComida;
    }

    public List<Nino> getNinos() {
        return new ArrayList<>(ninos);
    }

    public List<Persona> getPersonas() {
        return new ArrayList<>(personas);
    }

    public List<Menu> getMenus() {
        return new ArrayList<>(menus);
    }

    public List<Plato> getPlatos() {
        return new ArrayList<>(platos);
    }

    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(ingredientes);
    }
}