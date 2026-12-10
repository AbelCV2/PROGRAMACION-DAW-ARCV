package Relacion_Ejercicios.Ejercicio8;

public class Persona {

    String nombre, telefono, poblacion;
    String edad;

    public Persona() {
    }

    public Persona(String nombre, String edad, String telefono, String poblacion) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.poblacion = poblacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Telefono: " + telefono);
        System.out.println("Poblacion: " + poblacion);
    }

}
