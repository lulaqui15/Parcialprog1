

public class EmpresaTransporte {
    private String nombre;
    private Vehiculo [] flota;

    public EmpresaTransporte(String nombre) {
        this.nombre = nombre;
        this.flota = new Vehiculo[10];  
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarVehiculo(Vehiculo v) {
        for (int i = 0; i < flota.length; i++) {
            if (flota[i] == null) {
                flota[i] = v;
                break;
            }
        }
    }

    public void mostrarFlota() {
        System.out.println("TRANSPORTES " + nombre + ":");
        for (Vehiculo v : flota) {
            System.out.println(v.mostrarDatos());
        }
    }

    public int calcularCapacidadTotal() {
        int total = 0;
        for (Vehiculo v : flota) {
            total += v.getCapacidad();
        }
        return total;
    }

    public void ordenarPorCapacidad() {
        int n = flota.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (flota[j].getCapacidad() < flota[j + 1].getCapacidad()) {
                    Vehiculo max = flota[j];
                    flota[j] = flota[j + 1];
                    flota[j + 1] = max;
                }
            }
        }
    }

    public void buscarPorTipo(String tipo) {
        System.out.println("Vehículos de tipo '" + tipo + "':");
        boolean encontrado = false;
        for (Vehiculo v : flota) {
            if (v.getClass().getName().equalsIgnoreCase(tipo)) {
                System.out.println(v.mostrarDatos());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron vehículos de tipo " + tipo + ".");
        }

    }
    
}