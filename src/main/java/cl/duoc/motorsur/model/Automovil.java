package cl.duoc.motorsur.model;

public class Automovil extends Vehiculo {
    private int cantidadPuertas;
    private String combustible;

    public Automovil(String marca, String modelo, int anoFabricacion, int kilometraje, int cantidadPuertas, String combustible, Propietario propietario, String patente) {
        super(marca, modelo, anoFabricacion, kilometraje, propietario, patente);

        //Patente
        if (!getPatente().matches("[A-Z]{4}[0-9]{2} | [A-Z]{2}[0-9]{4}")) {
            throw new IllegalArgumentException("La patente del auto debe tener 4 letras y 2 dígitos, o 2 letras y 4 dígitos");
        }
        setCantidadPuertas(cantidadPuertas);
        setCombustible(combustible);
    }

    //Cantidad Puertas
    public int getCantidadPuertas() {
        return cantidadPuertas;
    }
    public void setCantidadPuertas(int cantidadPuertas) {
        if  (cantidadPuertas <2 || cantidadPuertas > 5) {
            throw new IllegalArgumentException("El auto debe tener entre 2 y 5 puertas");
        }
        this.cantidadPuertas = cantidadPuertas;
    }

    //Combustible
    public String getCombustible() {
        return combustible;
    }
    public void setCombustible(String combustible) {
        if (combustible == null ||
                (!combustible.equals("Bencina") &&
                        !combustible.equals("Diésel") &&
                        !combustible.equals("Eléctrico"))) {
            throw new IllegalArgumentException("Combustible no valido (Bencina, Diesel, Electrico");
        }
        this.combustible = combustible;
    }


    //Costo Mantencion
    @Override
    public int calcularCostoMantencion() {
        int costo = 45000;

        if (combustible.equals("Diésel")) {
            costo = costo + 12000;
        } else if (combustible.equals("Eléctrico")) {
            costo = costo - 10000;
        }

        return costo;
    }

}