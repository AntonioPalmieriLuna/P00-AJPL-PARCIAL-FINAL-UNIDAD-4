import domain.model.CategoriaIngrediente;
import domain.model.Guarderia;
import domain.model.Ingrediente;
import domain.model.Menu;
import domain.model.Nino;
import domain.model.PersonaAutorizada;
import domain.model.Plato;
import domain.model.ResponsablePago;
import ui.MenuConsola;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //Instanciar la guarderia con tarifas mensuales y diarias
        Guarderia guarderia = new Guarderia(
                "Guarderia Pequenos Exploradores",
                "Manga Calle Real #24-15, Cartagena",
                "605-6601234",
                450000.0,
                18000.0
        );

        //Crear ingredientes catalogados por categoria
        Ingrediente leche = new Ingrediente("Leche entera", CategoriaIngrediente.LACTEO);
        Ingrediente queso = new Ingrediente("Queso campesino", CategoriaIngrediente.LACTEO);
        Ingrediente mani = new Ingrediente("Mani triturado", CategoriaIngrediente.FRUTO_SECO);
        Ingrediente trigo = new Ingrediente("Harina de trigo", CategoriaIngrediente.GLUTEN);
        Ingrediente pollo = new Ingrediente("Pechuga de pollo", CategoriaIngrediente.CARNE);
        Ingrediente zanahoria = new Ingrediente("Zanahoria", CategoriaIngrediente.VERDURA);
        Ingrediente arroz = new Ingrediente("Arroz blanco", CategoriaIngrediente.OTRO);
        Ingrediente banano = new Ingrediente("Banano", CategoriaIngrediente.FRUTA);

        //Crear platos y asociar sus ingredientes
        Plato arrozConPollo = new Plato("Arroz con pollo y verduras", 9500.0);
        arrozConPollo.agregarIngrediente(arroz);
        arrozConPollo.agregarIngrediente(pollo);
        arrozConPollo.agregarIngrediente(zanahoria);

        Plato cremaZanahoria = new Plato("Crema suave de zanahoria", 5000.0);
        cremaZanahoria.agregarIngrediente(zanahoria);
        cremaZanahoria.agregarIngrediente(leche);

        Plato galletasMani = new Plato("Galletas caseras de mani", 4000.0);
        galletasMani.agregarIngrediente(trigo);
        galletasMani.agregarIngrediente(mani);

        Plato frutaPicada = new Plato("Compota natural de banano", 3500.0);
        frutaPicada.agregarIngrediente(banano);

        //Crear menus completos
        Menu menu1 = new Menu(1, "Menu Tradicional Infantil", LocalDate.of(2026, 11, 2));
        menu1.agregarPlato(arrozConPollo);
        menu1.agregarPlato(frutaPicada);

        Menu menu2 = new Menu(2, "Menu Cremoso y Galletas", LocalDate.of(2026, 11, 3));
        menu2.agregarPlato(cremaZanahoria);
        menu2.agregarPlato(galletasMani);

        guarderia.registrarMenu(menu1);
        guarderia.registrarMenu(menu2);

        //Registrar responsables de pago, personas autorizadas y niños
        ResponsablePago mamaSofia = new ResponsablePago("1047412398", "Laura Mendoza", "Bocagrande Cra 3", "ES91-2100-0418-4502");
        mamaSofia.agregarTelefono("3004567890");

        PersonaAutorizada abuelaSofia = new PersonaAutorizada("45489123", "Carmen Ruiz", "Pie de la Popa");
        abuelaSofia.agregarTelefono("3109876543");

        Nino sofia = new Nino(
                "MAT-001",
                "Sofia Martinez Mendoza",
                "Bocagrande Cra 3",
                LocalDate.of(2023, 4, 12),
                LocalDate.of(2026, 2, 1),
                mamaSofia,
                "Madre"
        );
        sofia.agregarAlergia(leche);
        sofia.agregarAlergia(mani);
        sofia.agregarAutorizacion(mamaSofia, "Madre", true);
        sofia.agregarAutorizacion(abuelaSofia, "Abuela materna", true);

        ResponsablePago papaMateo = new ResponsablePago("73198456", "Carlos Torres", "Castillogrande Calle 5", "ES12-0049-1500-0512");
        papaMateo.agregarTelefono("3152223344");

        Nino mateo = new Nino(
                "MAT-002",
                "Mateo Torres Gomez",
                "Castillogrande Calle 5",
                LocalDate.of(2022, 9, 20),
                LocalDate.of(2026, 1, 15),
                papaMateo,
                "Padre"
        );
        mateo.agregarAutorizacion(papaMateo, "Padre", true);

        guarderia.registrarNino(sofia);
        guarderia.registrarNino(mateo);

        //Registrar consumos de ejemplo en noviembre de 2026
        sofia.registrarConsumo(LocalDate.of(2026, 11, 2), menu1);
        sofia.registrarConsumo(LocalDate.of(2026, 11, 4), menu1);

        mateo.registrarConsumo(LocalDate.of(2026, 11, 2), menu1);
        mateo.registrarConsumo(LocalDate.of(2026, 11, 3), menu2);
        mateo.registrarConsumo(LocalDate.of(2026, 11, 5), menu1);

        //Iniciar interfaz de consola
        MenuConsola consola = new MenuConsola(guarderia);
        consola.iniciar();
    }
}