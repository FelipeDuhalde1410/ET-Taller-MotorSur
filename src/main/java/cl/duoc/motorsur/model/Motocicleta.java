package cl.duoc.motorsur.model;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipoUso;

    public Motocicleta(String marca, String modelo, int anoFabricacion, int kilometraje, int cilindrada, String tipoUso, Propietario propietario) {
        super(marca, modelo, anoFabricacion, kilometraje, propietario);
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
