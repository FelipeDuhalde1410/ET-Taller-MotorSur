package cl.duoc.motorsur.model;

public class PruebaPropietario {

    public static void main(String[] args) {
        Propietario propietario = new Propietario(
                "12345678-9",
                "Juan Pérez",
                "912345678"
        );
        //AUTO 1
        Automovil auto = new Automovil(
                "Toyota",
                "Corolla",
                2020,
                50000,
                4,
                "Bencina",
                propietario,
                "BCDF12"
        );

        System.out.println("Marca: " + auto.getMarca());
        System.out.println("Modelo: " + auto.getModelo());
        System.out.println("Patente: " + auto.getPatente());
        System.out.println("Propietario: " + auto.getPropietario().getNombreCompleto());
        System.out.println("Costo: $" + auto.calcularCostoMantencion());

        System.out.println("Estado inicial: " + auto.getEstado());

        auto.avanzarEstado();
        System.out.println("Nuevo estado: " + auto.getEstado());

        auto.avanzarEstado();
        System.out.println("Nuevo estado: " + auto.getEstado());

        auto.avanzarEstado();
        System.out.println("Nuevo estado: " + auto.getEstado());

        Gestionable gestion = auto;
        System.out.println("Estado mediante la interfaz: " + gestion.getEstado());

        //MOTO 1
        Motocicleta moto = new Motocicleta(
                "Honda",
                "CB",
                2022,
                10000,
                251,
                "Urbana",
                propietario,
                "BCD12"
        );

        //CAMION 1
        Camion camion = new Camion(
                "Volvo",
                "FH",
                2021,
                80000,
                20.5,
                3,
                propietario,
                "AB1234"
        );

        System.out.println("Patente de la moto: " + moto.getPatente());
        System.out.println("Costo de la moto: $" + moto.calcularCostoMantencion());
        System.out.println("Patente del camión: " + camion.getPatente());
        System.out.println("Costo del camión: $" + camion.calcularCostoMantencion());

        //AUTO 2
        try {
            new Automovil(
                    "Toyota",
                    "Corolla",
                    2020,
                    50000,
                    4,
                    "Bencina",
                    propietario,
                    "BCD12"
            );

            System.out.println("Error: se aceptó una patente inválida.");
        } catch (IllegalArgumentException e) {
            System.out.println("Patente rechazada: " + e.getMessage());
        }

        moto.recuperarEstado("Listo");
        System.out.println("Estado recuperado de la moto: " + moto.getEstado());

        moto.avanzarEstado();
        System.out.println("Estado después de avanzar: " + moto.getEstado());

        // Una motocicleta de 250 cc conserva el costo base.
        Motocicleta moto250 = new Motocicleta(
                "Honda",
                "CB",
                2022,
                10000,
                250,
                "Urbana",
                propietario,
                "DEF34"
        );

        System.out.println("Moto de 250 cc: $" + moto250.calcularCostoMantencion());

// Un automóvil eléctrico recibe el descuento de $10.000.
        Automovil autoElectrico = new Automovil(
                "Nissan",
                "Leaf",
                2021,
                30000,
                4,
                "Eléctrico",
                propietario,
                "GHJK56"
        );

        System.out.println("Auto eléctrico: $" + autoElectrico.calcularCostoMantencion());

        try {
            camion.setCantidadEjes(10);
            System.out.println("Error: se aceptaron 10 ejes.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ejes rechazados: " + e.getMessage());
        }








    }
}
