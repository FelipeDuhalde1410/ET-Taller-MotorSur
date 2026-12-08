package cl.duoc.motorsur.model;

public abstract class Vehiculo implements Gestionable {

    private String marca;
    private String modelo;
    private int anoFabricacion;
    private int kilometraje;
    private Propietario propietario;
    private final String patente;
    private String estado;

    // Constructor
    protected Vehiculo(String marca, String modelo, int anoFabricacion,
                       int kilometraje, Propietario propietario, String patente) {
        setMarca(marca);
        setModelo(modelo);
        setAnoFabricacion(anoFabricacion);
        setKilometraje(kilometraje);
        setPropietario(propietario);

        // Patente
        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }
        this.patente = patente.trim().toUpperCase(java.util.Locale.ROOT);

        // Estado inicial
        this.estado = "Recibido";
    }

    // Marca
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca;
    }

    // Modelo
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo;
    }

    // Año de fabricación
    public int getAnoFabricacion() {
        return anoFabricacion;
    }

    public void setAnoFabricacion(int anoFabricacion) {
        if (anoFabricacion < 1980 || anoFabricacion > 2026) {
            throw new IllegalArgumentException(
                    "El año de fabricación debe estar entre 1980 y 2026."
            );
        }
        this.anoFabricacion = anoFabricacion;
    }

    // Kilometraje
    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        if (kilometraje < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
        }
        this.kilometraje = kilometraje;
    }

    // Propietario
    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario es obligatorio.");
        }
        this.propietario = propietario;
    }

    // Costo de mantención
    public abstract int calcularCostoMantencion();

    // Patente
    public String getPatente() {
        return patente;
    }

    // Estado
    @Override
    public String getEstado() {
        return estado;
    }
    public void recuperarEstado(String estadoGuardado) {
        if (estadoGuardado == null ||
                (!estadoGuardado.equals("Recibido") &&
                        !estadoGuardado.equals("En reparación") &&
                        !estadoGuardado.equals("Listo") &&
                        !estadoGuardado.equals("Entregado"))) {
            throw new IllegalArgumentException("El estado guardado no es válido.");
        }

        this.estado = estadoGuardado;
    }

    @Override
    public void avanzarEstado() {
        if (estado.equals("Recibido")) {
            estado = "En reparación";
        } else if (estado.equals("En reparación")) {
            estado = "Listo";
        } else if (estado.equals("Listo")) {
            estado = "Entregado";
        } else {
            throw new IllegalStateException("El vehículo ya fue entregado.");
        }
    }
}