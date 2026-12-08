package cl.duoc.motorsur.model;

public class PruebaPropietario {

    public static void main(String[] args) {
        Propietario propietario = new Propietario(
                "12345678-9",
                "Juan Pérez",
                "912345678"
        );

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
    }
}
