package Proyecto1;

import Relacion_Ejercicios.Ejercicio8.Persona;

public class Personaje {
    String nombre;
    int vida;
    int ataque;
    int defensa;
    public enum Tipo {CABALLERO, MAGO, ORCO}
    Tipo tipo;

    public Personaje() {}

    public Personaje(String nombre, int vida, int ataque, int defensa, Tipo tipo) {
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

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    

    // public void Atacar(Personaje p) {
    //     p.getAtaque();

    //     Personaje p2 = new Personaje();

    //     p2.getVida();
    //     p2.getDefensa();

    //     p2.setVida((p2.getVida())-(p.getAtaque()-p2.getDefensa()));

    //     if (p2.getVida()<=0) {
    //         p2.setVida(0);
    //     }
    // }

        public void Atacar(Personaje p) {

        int daño;

        daño=this.ataque-p.getDefensa();

        if (daño<0) {
            daño=0;
        }

        p.setVida(p.getVida()-daño);

        if (p.getVida()<=0) {
            p.setVida(0);
        }

        // AHORA SE MOSTRARAN LOS DATOS DESPUES DEL TURNO

        System.out.println(this.nombre+" ataca a "+p.getNombre());
        System.out.println("Daño causado: "+daño);
        System.out.println("Vida restante de "+p.getNombre()+": "+p.getVida());
    }

    public boolean EstaVivo() { // METODO BOOELANO PARA COMPROBAR SI UN PERSONAJE ESTA VIVO O NO
        if(this.vida>0) {
            return true;
        }

        else {
            return false;
        }
     }

    public void MostrarPersonaje() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Tipo: " + this.tipo);
        System.out.println("Vida: " + this.vida);
        System.out.println("Ataque: " + this.ataque);
        System.out.println("Defensa: " + this.defensa);
    }
}
