package Examen_Unidad3.Ejercicio2;

public class Mago {
    
    String nombre;
    int vida;

    Hechizo hechizo;

    public Mago() {}

    public Mago(String nombre, int vida) {
        this.nombre=nombre;
        this.vida=vida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Mago(Mago otra) {
        this.nombre=otra.getNombre();
        this.vida=otra.getVida();
        this.hechizo=otra.getHechizo();
    }


    public void ImprimirMago() {
        System.out.println("Nombre del Mago: "+getNombre());
        System.out.println("Vida del Mago: "+getVida());
    }

    public int RecibirDano(int dano) {
        vida=vida-dano;
        return vida;
    }

    public Hechizo getHechizo() {
        return hechizo;
    }

    public void setHechizo(Hechizo hechizo) {
        this.hechizo = hechizo;
    }

    public void ImprimirDanoRecibido() {
        System.out.println("Vida restante del Mago " +getNombre()+ " : "+getVida());
    }
}
