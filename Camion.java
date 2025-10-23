public class Camion extends Vehiculo {
    private double capacidadCarga;

    public Camion(String patente, String marca, int capacidad, double capacidadCarga) {
        super(patente, marca, capacidad);
        this.capacidadCarga = capacidadCarga;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public String mostrarDatos() {
        return "Camión " + getMarca() + ", Carga: " + capacidadCarga + " toneladas";
    }
}  
