package cl.duoc.motorsur.model;

public class Camion extends Vehiculo {
    private double capacidadCarga;
    private int cantidadEjes;

    public Camion(String marca, String modelo, int anoFabricacion, int kilometraje,
                  double capacidadCarga, int cantidadEjes, Propietario propietario,
                  String patente) {
        super(marca, modelo, anoFabricacion, kilometraje, propietario, patente);

        if (!getPatente().matches("[A-Z]{4}[0-9]{2} | [A-Z]{2}[0-9]{4}")) {
            throw new IllegalArgumentException("La patente del camión debe tener 4 letras y 2 dígitos, o 2 letras y 4 dígitos");
        }
        setCapacidadCarga(capacidadCarga);
        setCantidadEjes(cantidadEjes);
    }

    //Capacidad Carga
    public double getCapacidadCarga() {
        return capacidadCarga;
    }
    public void setCapacidadCarga(double capacidadCarga) {
        if(!(capacidadCarga >0 && capacidadCarga <= 45)){
            throw new IllegalArgumentException("La capacidad no puede ser negativa y tiene que ser hasta 45 toneladas");
        }
        this.capacidadCarga = capacidadCarga;
    }

    //Cantidad Ejes
    public int getCantidadEjes() {
        return cantidadEjes;
    }
    public void setCantidadEjes(int cantidadEjes) {
        if (cantidadEjes < 2 || cantidadEjes > 9) {
            throw new IllegalArgumentException("El camion debe tener entre 2 y 9 ejes");
        }
        this.cantidadEjes = cantidadEjes;
    }
    @Override
    public int calcularCostoMantencion() {
        return 80000 + (15000 * cantidadEjes);
    }
}
