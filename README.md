# Sistema de Gestión de Guardería

Proyecto final de **Programación Orientada a Objetos (Unidad 4)** desarrollado en Java con estructura **Apache Maven**. El sistema modela la operación administrativa, alimentaria y de facturación de una guardería infantil aplicando encapsulamiento, herencia, polimorfismo, composición y agregación.

## Funcionalidades Principales

- **Gestión de matrículas y bajas:** Registro de niños con matrícula única, fechas de ingreso/baja y control de estado activo.
- **Control de recogida y pagos:** Diferenciación entre responsables de pago (con cuenta bancaria asociada) y personas autorizadas (familiares o terceros) para recoger a cada niño.
- **Catálogo nutricional y control de alergias:** Organización de menús compuestos por platos e ingredientes categorizados (`LACTEO`, `FRUTO_SECO`, `GLUTEN`, `CARNE`, `VERDURA`, `FRUTA`, `OTRO`), bloqueando automáticamente el consumo de menús que contengan alérgenos registrados para un niño.
- **Registro de consumos y facturación mensual:** Seguimiento diario de comidas, consulta de última fecha de consumo y liquidación mensual sumando el cargo fijo más los días efectivos de comedor.

## Estructura del Proyecto

```text
POO-AJPL-PARCIAL-FINAL-UNIDAD-4/
├── docs/
│   └── Diagrama de clase Guardería.png
├── src/
│   └── main/
│       └── java/
│           ├── domain/
│           │   └── model/
│           │       ├── AutorizacionRecogida.java
│           │       ├── CategoriaIngrediente.java
│           │       ├── ConsumoMenu.java
│           │       ├── GastoMensual.java
│           │       ├── Guarderia.java
│           │       ├── Ingrediente.java
│           │       ├── Menu.java
│           │       ├── Nino.java
│           │       ├── Persona.java
│           │       ├── PersonaAutorizada.java
│           │       ├── Plato.java
│           │       └── ResponsablePago.java
│           ├── ui/
│           │   └── MenuConsola.java
│           └── Main.java
├── .gitignore
├── LICENSE
├── pom.xml
└── README.md