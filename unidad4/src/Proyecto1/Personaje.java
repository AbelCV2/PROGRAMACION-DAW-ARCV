package Proyecto1;

import Relacion_Ejercicios.Ejercicio8.Persona;

public class Personaje {
    String nombre;
    int vida;
    int ataque;
    int defensa;
    int tipo;

    public Personaje() {}

    public Personaje(String nombre, int vida, int ataque, int defensa, int tipo) {
        this.nombre=nombre;
        this.vida=vida;
        this.ataque=ataque;
        this.defensa=defensa;
        this.tipo=tipo;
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

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public void Atacar(Personaje p) {
        p.getAtaque();

        Personaje p2 = new Personaje();

        p2.getVida();
        p2.getDefensa();

        p2.setVida((p2.getVida())-(p.getAtaque()-p2.getDefensa()));

        if (p2.getVida()<=0) {
            p2.setVida(0);
        }
    }

    public void EstaVivo(Personaje p) {
        if(p.getVida()<=0) {
            System.out.println(p.getNombre()+" está muerto");
        }

        else {
            System.out.println(p.getNombre()+" aun vive");
        }
     }
}
