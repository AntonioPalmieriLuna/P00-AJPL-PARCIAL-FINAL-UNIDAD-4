package ui;

import domain.model.AutorizacionRecogida;
import domain.model.CategoriaIngrediente;
import domain.model.ConsumoMenu;
import domain.model.GastoMensual;
import domain.model.Guarderia;
import domain.model.Ingrediente;
import domain.model.Menu;
import domain.model.Nino;
import domain.model.Persona;
import domain.model.PersonaAutorizada;
import domain.model.Plato;
import domain.model.ResponsablePago;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private Guarderia guarderia;
    private Scanner scanner;

    public MenuConsola(Guarderia guarderia) {
        this.guarderia = guarderia;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            mostrarOpciones();
            opcion = leerEntero("Seleccione una opcion: ");
            System.out.println();

            try {
                switch (opcion) {
                    case 1:
                        listarNinos();
                        break;
                    case 2:
                        registrarNuevoNino();
                        break;
                    case 3:
                        darDeBajaNino();
                        break;
                    case 4:
                        gestionarAlergiaNino();
                        break;
                    case 5:
                        gestionarAutorizacionRecogida();
                        break;
                    case 6:
                        consultarCatalogoComidas();
                        break;
                    case 7:
                        registrarConsumoComida();
                        break;
                    case 8:
                        consultarUltimaComida();
                        break;
                    case 9:
                        generarFacturacionMensual();
                        break;
                    case 0:
                        System.out.println("Cerrando sistema de " + guarderia.getNombre() + "...");
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente nuevamente.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private void mostrarOpciones() {
        System.out.println("--------------------------------------------------------------------");
        System.out.println("   SISTEMA DE GESTION - " + guarderia.getNombre().toUpperCase());
        System.out.println("----------------------------------------------------------------------");
        System.out.println("1. Listar niños matriculados (activos y bajas)");
        System.out.println("2. Matricular nuevo niño");
        System.out.println("3. Dar de baja a un niño");
        System.out.println("4. Registrar alergia a un niño");
        System.out.println("5. Autorizar persona para recoger a un niño");
        System.out.println("6. Consultar menus, platos e ingredientes");
        System.out.println("7. Registrar consumo diario de menu");
        System.out.println("8. Consultar fecha de ultima comida de un niño");
        System.out.println("9. Generar gasto mensual y cargo a cuenta");
        System.out.println("0. Salir");
        System.out.println("------------------------------------------------------------------------");
    }

    private void listarNinos() {
        List<Nino> todos = guarderia.getNinos();
        if (todos.isEmpty()) {
            System.out.println("No hay niños registrados.");
            return;
        }
        System.out.println("--- LISTADO GENERAL DE NIÑOS (" + todos.size() + ") ---");
        for (Nino nino : todos) {
            System.out.println(nino);
            System.out.println("   Responsable pago: " + nino.getResponsablePago().getNombre()
                    + " (" + nino.getRelacionResponsablePago() + ") - Cuenta: "
                    + nino.getResponsablePago().getNumeroCuentaBancaria());
            if (nino.tieneAlergias()) {
                System.out.println("   Alergias: " + nino.getAlergias());
            } else {
                System.out.println("   Alergias: Ninguna registrada");
            }
            if (!nino.getAutorizaciones().isEmpty()) {
                System.out.println("   Autorizados a recoger: " + nino.getAutorizaciones());
            }
        }
    }

    private void registrarNuevoNino() {
        System.out.println("--- MATRICULA DE NUEVO NIÑO ---");
        String matricula = leerTexto("Numero de matricula: ");
        String nombre = leerTexto("Nombre completo del niño: ");
        String direccion = leerTexto("Direccion: ");
        LocalDate fechaNacimiento = leerFecha("Fecha de nacimiento (AAAA-MM-DD): ");
        LocalDate fechaIngreso = leerFecha("Fecha de ingreso (AAAA-MM-DD): ");

        System.out.println("\nDatos del Responsable de Pago:");
        String dniResp = leerTexto("DNI del responsable: ");
        String nombreResp = leerTexto("Nombre del responsable: ");
        String dirResp = leerTexto("Direccion del responsable: ");
        String telefonoResp = leerTexto("Telefono de contacto: ");
        String cuenta = leerTexto("Numero de cuenta bancaria: ");
        String relacion = leerTexto("Parentesco o relacion con el niño (Madre, Padre, Tutor...): ");

        ResponsablePago responsable = new ResponsablePago(dniResp, nombreResp, dirResp, cuenta);
        responsable.agregarTelefono(telefonoResp);

        Nino nuevoNino = new Nino(matricula, nombre, direccion, fechaNacimiento, fechaIngreso, responsable, relacion);
        // El responsable de pago tambien queda autorizado por defecto para recoger al niño
        nuevoNino.agregarAutorizacion(responsable, relacion, true);

        guarderia.registrarNino(nuevoNino);
        System.out.println("Niño matriculado correctamente: " + nuevoNino);
    }

    private void darDeBajaNino() {
        String matricula = leerTexto("Ingrese la matricula del niño a dar de baja: ");
        Nino nino = guarderia.buscarNinoPorMatricula(matricula);
        if (nino == null) {
            System.out.println("No se encontro ningun niño con esa matricula.");
            return;
        }
        LocalDate fechaBaja = leerFecha("Fecha de baja (AAAA-MM-DD): ");
        nino.darDeBaja(fechaBaja);
        System.out.println("Baja registrada correctamente: " + nino);
    }

    private void gestionarAlergiaNino() {
        String matricula = leerTexto("Matricula del niño: ");
        Nino nino = guarderia.buscarNinoPorMatricula(matricula);
        if (nino == null) {
            System.out.println("No se encontro ningun niño con esa matricula.");
            return;
        }

        System.out.println("Ingredientes catalogados:");
        List<Ingrediente> catalogo = guarderia.getIngredientes();
        for (int i = 0; i < catalogo.size(); i++) {
            System.out.println((i + 1) + ". " + catalogo.get(i));
        }

        String nombreIng = leerTexto("Nombre del ingrediente alergeno: ");
        Ingrediente encontrado = null;
        for (Ingrediente ing : catalogo) {
            if (ing.getNombre().equalsIgnoreCase(nombreIng)) {
                encontrado = ing;
                break;
            }
        }

        if (encontrado == null) {
            System.out.println("Categorias disponibles: LACTEO, FRUTO_SECO, GLUTEN, CARNE, VERDURA, FRUTA, OTRO");
            String catTexto = leerTexto("Categoria del nuevo ingrediente: ").toUpperCase();
            CategoriaIngrediente categoria = CategoriaIngrediente.valueOf(catTexto);
            encontrado = new Ingrediente(nombreIng, categoria);
            guarderia.registrarIngrediente(encontrado);
        }

        nino.agregarAlergia(encontrado);
        System.out.println("Alergia registrada. Alergias actuales de " + nino.getNombre() + ": " + nino.getAlergias());
    }

    private void gestionarAutorizacionRecogida() {
        String matricula = leerTexto("Matricula del niño: ");
        Nino nino = guarderia.buscarNinoPorMatricula(matricula);
        if (nino == null) {
            System.out.println("No se encontro ningun niño con esa matricula.");
            return;
        }

        String dni = leerTexto("DNI de la persona autorizada: ");
        String nombre = leerTexto("Nombre completo: ");
        String direccion = leerTexto("Direccion: ");
        String telefono = leerTexto("Telefono: ");
        String relacion = leerTexto("Relacion con el niño (Abuela, Tio, Ninera...): ");
        String respFamiliar = leerTexto("Es familiar? (S/N): ");
        boolean esFamiliar = respFamiliar.equalsIgnoreCase("S");

        PersonaAutorizada persona = new PersonaAutorizada(dni, nombre, direccion);
        persona.agregarTelefono(telefono);

        guarderia.registrarPersona(persona);
        AutorizacionRecogida aut = nino.agregarAutorizacion(persona, relacion, esFamiliar);
        System.out.println("Autorizacion agregada correctamente: " + aut);
    }

    private void consultarCatalogoComidas() {
        System.out.println("--- MENUS DISPONIBLES EN LA GUARDERIA ---");
        for (Menu menu : guarderia.getMenus()) {
            System.out.println(menu + " | Precio referencia platos: $" + menu.calcularPrecio());
            for (Plato plato : menu.getPlatos()) {
                System.out.println("   - Plato: " + plato.getNombre() + " -> Ingredientes: " + plato.getIngredientes());
            }
        }
    }

    private void registrarConsumoComida() {
        String matricula = leerTexto("Matricula del niño: ");
        Nino nino = guarderia.buscarNinoPorMatricula(matricula);
        if (nino == null) {
            System.out.println("No se encontro ningun niño con esa matricula.");
            return;
        }

        consultarCatalogoComidas();
        int numeroMenu = leerEntero("Numero de ID del menu consumido: ");
        Menu menu = guarderia.buscarMenuPorNumero(numeroMenu);
        if (menu == null) {
            System.out.println("No existe un menu con ese numero.");
            return;
        }

        LocalDate fechaConsumo = leerFecha("Fecha de consumo (AAAA-MM-DD): ");
        ConsumoMenu registro = nino.registrarConsumo(fechaConsumo, menu);
        System.out.println("Consumo registrado con exito: " + nino.getNombre() + " -> " + registro);
    }

    private void consultarUltimaComida() {
        String matricula = leerTexto("Matricula del niño: ");
        Nino nino = guarderia.buscarNinoPorMatricula(matricula);
        if (nino == null) {
            System.out.println("No se encontro ningun niño con esa matricula.");
            return;
        }
        LocalDate ultima = nino.obtenerFechaUltimaComida();
        if (ultima == null) {
            System.out.println(nino.getNombre() + " aun no tiene comidas registradas.");
        } else {
            System.out.println("Ultima comida registrada de " + nino.getNombre() + ": " + ultima);
        }
    }

    private void generarFacturacionMensual() {
        String matricula = leerTexto("Matricula del niño: ");
        Nino nino = guarderia.buscarNinoPorMatricula(matricula);
        if (nino == null) {
            System.out.println("No se encontro ningun niño con esa matricula.");
            return;
        }

        int mes = leerEntero("Mes a liquidar (1-12): ");
        int anio = leerEntero("Anio (ej. 2026): ");

        GastoMensual gasto = nino.generarGastoMensual(
                mes,
                anio,
                guarderia.getCostoFijoMensual(),
                guarderia.getCostoDiarioComida()
        );

        System.out.println("--- RECIBO MENSUAL GENERADO ---");
        System.out.println("Niño: " + nino.getNombre() + " [" + nino.getNumeroMatricula() + "]");
        System.out.println("Titular del cobro: " + gasto.getResponsablePago().getNombre());
        System.out.println(gasto);
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero entero valido.");
            }
        }
    }

    private LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return LocalDate.parse(entrada);
            } catch (DateTimeParseException e) {
                System.out.println("Formato invalido. Use el formato AAAA-MM-DD (ejemplo: 2026-11-15).");
            }
        }
    }
}