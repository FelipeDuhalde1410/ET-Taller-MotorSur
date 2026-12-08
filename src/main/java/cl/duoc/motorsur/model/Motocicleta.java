package cl.duoc.motorsur.model;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipoUso;

    public Motocicleta(String marca, String modelo, int anoFabricacion, int kilometraje,
                       int cilindrada, String tipoUso, Propietario propietario,
                       String patente) {
        super(marca, modelo, anoFabricacion, kilometraje, propietario, patente);

        if (!getPatente().matches("[A-Z]{3}[0-9]{2}")) {
            throw new IllegalArgumentException("La patente de la motocicleta debe tener 3 letras y 2 dígitos");
        }
        setCilindrada(cilindrada);
        setTipoUso(tipoUso);
    }

    //Cilindrada
    public int getCilindrada() {
        return cilindrada;
    }
    public void setCilindrada(int cilindrada) {
        if  (cilindrada < 50 || cilindrada >2000) {
            throw new IllegalArgumentException("Cilindrada debe estar entre 50 y 2000 cc");
        }
        this.cilindrada = cilindrada;
    }

    //Tipo Uso
    public String getTipoUso() {
        return tipoUso;
    }
    public void setTipoUso(String tipoUso) {
        if (tipoUso == null || (!tipoUso.equals("Urbana") &&
                !tipoUso.equals("Deportiva") &&
                !tipoUso.equals("TodoTerreno"))) {
            throw new IllegalArgumentException("Tipo de motocicleta no valida (Urbana, Deportiva, TodoTerreno)");
        }
        this.tipoUso = tipoUso;
    }
    @Override
    public int calcularCostoMantencion() {
        int costo = 28000;

        if (cilindrada > 250) {
            costo = costo + 7000;
        }

        return costo;
    }

}
