package Examen_Unidad3.Ejercicio1;

public class Vehiculo {
    
    // ATRIBUTOS
    String matricula, modelo, cod_vehiculo;

    Poliza poliza;

    Cliente cliente;
    // CONSTRUCTOR POR DEFECTO

    public Vehiculo() {}

    // CONSTRUCTOR POR PARAMETROS

    public Vehiculo(String matricula, String modelo, String cod_vehiculo) {
        this.matricula=matricula;
        this.modelo=modelo;
        this.cod_vehiculo=cod_vehiculo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCod_vehiculo() {
        return cod_vehiculo;
    }

    public void setCod_vehiculo(String cod_vehiculo) {
        this.cod_vehiculo = cod_vehiculo;
    }

    // CONSTRUCTOR POR COPIA

    public Vehiculo(Vehiculo otra) {
        this.matricula=otra.getMatricula();
        this.modelo=otra.getModelo();
        this.cod_vehiculo=otra.getCod_vehiculo();
    }

    public void ImprimirVehiculo() {
        System.out.println("Matricula: "+getMatricula());
        System.out.println("Modelo: "+getModelo());
        System.out.println("Codigo: "+getCod_vehiculo());

        System.out.println("Poliza: "+poliza.getCod_poliza());
        System.out.println("Cliente: "+cliente.getCod_cliente());
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Poliza getPoliza() {
        return poliza;
    }

    public void setPoliza(Poliza poliza) {
        this.poliza = poliza;
    }

    
}
