package Examen_Unidad3.Ejercicio1;

public class Cliente {
    

    // ATRIBUTOS

    String dni, cod_cliente, nombre, apellido, edad, direccion;
    //CONSTRUCTOR POR DEFECTO - VACIO
    public Cliente() {}

    // CONSTRUCTOR POR PARAMETROS
    public Cliente(String dni, String cod_cliente, String nombre, String apellido, String edad, String direccion) {
        this.dni=dni;
        this.cod_cliente=cod_cliente;
        this.nombre=nombre;
        this.apellido=apellido;
        this.edad=edad;
        this.direccion=direccion;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCod_cliente() {
        return cod_cliente;
    }

    public void setCod_cliente(String cod_cliente) {
        this.cod_cliente = cod_cliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    // CONSTRUCTOR POR COPIA
    public Cliente(Cliente otra) {
        this.dni=otra.getDni();
        this.cod_cliente=otra.getCod_cliente();
        this.nombre=otra.getNombre();
        this.apellido=otra.getApellido();
        this.direccion=otra.getDireccion();
        this.edad=otra.getEdad();
    }


    public void ImprimirCliente() {
        System.out.println("DNI: "+getDni());
        System.out.println("Nombre: "+getNombre());
        System.out.println("Apellido: "+getApellido());
        System.out.println("Codigo: "+getCod_cliente());
        System.out.println("Edad: "+getEdad());
        System.out.println("Direccion: "+getDireccion());
    }
}
