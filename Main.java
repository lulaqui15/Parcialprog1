public class Main {
    public static void main(String[] args) {
        EmpresaTransporte empresa = new EmpresaTransporte("Lucila");

        
        empresa.agregarVehiculo(new Auto("ABC123", "Toyota", 5, 4));
        empresa.agregarVehiculo(new Camion("DEF456", "Honda", 5, 8.5));
        empresa.agregarVehiculo(new Auto("GHI789", "Ford", 5, 5));
        empresa.agregarVehiculo(new Camion("JKL012", "Fiat", 2, 12));


        System.out.println("--- Vehiculos ---");
        empresa.mostrarFlota();

        System.out.println("\n=== Capacidad Total ===");
        System.out.println("Capacidad total: " + empresa.calcularCapacidadTotal());


        System.out.println("\n---- Ordenar ----");
        empresa.ordenarPorCapacidad();  
        empresa.mostrarFlota();

    
        System.out.println("\n ----'Auto'----");
        empresa.buscarPorTipo("Auto");  

        System.out.println("\n ----'Camion'----");
        empresa.buscarPorTipo("Camionn");  

        
        System.out.println("\n  VEHICULOS 2 ");
        Vehiculo v1 = new Auto("AAA2", "Toyota", 3, 5);  
        Vehiculo v2 = new Camion("BBB6", "Honda", 5, 10.0); 
        System.out.println(v1.mostrarDatos());  
        System.out.println(v2.mostrarDatos()); 
    }
}
