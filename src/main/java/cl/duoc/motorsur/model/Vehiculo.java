package cl.duoc.motorsur.model;

public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private int anoFabricacion;
    private int kilometraje;
    private Propietario propietario;

    protected Vehiculo(String marca, String modelo, int anoFabricacion, int kilometraje, Propietario propietario) {
        setMarca(marca);
        setModelo(modelo);
        setAnoFabricacion(anoFabricacion);
        setKilometraje(kilometraje);
        setPropietario(propietario);
    }


    //Marca
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }
        this.marca = marca;
    }

    //Modelo
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar vacio");
        }
        this.modelo = modelo;
    }

    //Año Fabricacion
    public int getAnoFabricacion() {
        return anoFabricacion;
    }
    public void setAnoFabricacion(int anoFabricacion) {
        if (anoFabricacion < 1980 || anoFabricacion > 2026) {
            throw new IllegalArgumentException("El año de fabricacion debe ser entre 1980 e 2026");
        }
        this.anoFabricacion = anoFabricacion;
    }

    //Kilometraje
    public int getKilometraje() {
        return kilometraje;
    }
    public void setKilometraje(int kilometraje) {
        if  (kilometraje < 0){
            throw new IllegalArgumentException("El kilometraje no puede ser negativo");
        }
        this.kilometraje = kilometraje;
    }

    //Propietario
    public Propietario getPropietario() {
        return propietario;
    }
    public void setPropietario(Propietario propietario) {
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario es obligatorio.");
        }

        this.propietario = propietario;
    }

    //Costo Mantencion
    public abstract int calcularCostoMantencion();
}
