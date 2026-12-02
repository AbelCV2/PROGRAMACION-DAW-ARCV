package Examen_Unidad3.Ejercicio1;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente();

        Vehiculo vehiculo1 = new Vehiculo();

        Siniestro siniestro1 = new Siniestro();

        // VALORES A CLIENTE

        cliente1.setCod_cliente("ES2026");
        cliente1.setDni("Z229231Q");
        cliente1.setNombre("Raul");
        cliente1.setApellido("Sanchez");
        cliente1.setDireccion("Vera");
        cliente1.setEdad("24");
        

        cliente1.ImprimirCliente();

        // VALORES A VEHICULO

        vehiculo1.setCliente(cliente1);
        vehiculo1.setCod_vehiculo("ESP2027");
        vehiculo1.setMatricula("IJM925AS");
        vehiculo1.setModelo("Toyota");
        vehiculo1.setPoliza(null);

        vehiculo1.ImprimirVehiculo();

        // VALORES A SINIESTRO

        siniestro1.setAdelantamiento_indebido("Si");
        siniestro1.setAuto(vehiculo1);
        siniestro1.setCod_siniestro("PES2024");
        siniestro1.setColision_multiple("Si");
        siniestro1.setExceso_velocidad("Si");
        
        siniestro1.ImprimirSiniestro();
    }
}
