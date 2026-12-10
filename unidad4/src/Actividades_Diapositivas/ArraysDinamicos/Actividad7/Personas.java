package ArraysDinamicos.Actividad7;

public class Personas {
    String nombre, edad, telefono, poblacion;

    public Personas() {}

    public Personas(String nombre, String edad, String telefono, String poblacion) {
        this.nombre=nombre;
        this.edad=edad;
        this.telefono=telefono;
        this.poblacion=poblacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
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

    
}
