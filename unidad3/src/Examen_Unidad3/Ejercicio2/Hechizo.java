package Examen_Unidad3.Ejercicio2;

public class Hechizo {
    

    String nombre_hechizo;
    int potencia_ataque;

    public Hechizo() {}

    public Hechizo(String nombre_hechizo, int potencia_ataque) {
        this.potencia_ataque=potencia_ataque;
        this.nombre_hechizo=nombre_hechizo;
    }

    public String getNombre_hechizo() {
        return nombre_hechizo;
    }

    public void setNombre_hechizo(String nombre_hechizo) {
        this.nombre_hechizo = nombre_hechizo;
    }

    public int getPotencia_ataque() {
        return potencia_ataque;
    }

    public void setPotencia_ataque(int potencia_ataque) {
        this.potencia_ataque = potencia_ataque;
    }

    public void ImprimirHechizo() {
        System.out.println("Nombre del Hechizo: "+getNombre_hechizo());
        System.out.println("Potencia: "+getPotencia_ataque());
    }
}
