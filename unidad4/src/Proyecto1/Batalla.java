package Proyecto1;

import Proyecto1.Personaje.Tipo;

public class Batalla {
    Personaje[] humanos = {};

    Personaje[] orcos = {};

    public Batalla() {}

    public void CrearListaPersonaje() {
        humanos = new Personaje[10];
        orcos = new Personaje[8];

        // BUCLE PARA DARLES VALORES
        for (int i = 0; i < humanos.length; i++) {
            humanos[i] = new Personaje();
            humanos[i].setAtaque((int)((Math.random()*50)+1)); // BUCLE PARA DARLES VALORES DE ATAQUE
            humanos[i].setDefensa((int)((Math.random()*30)+1)); // ESTE PARA DARLES DEFENSA
            humanos[i].setVida((int)((Math.random()*200+100-1)+1)); // Y ESTE PARA DARLES VIDA
        }

        // EXACTAMENTE LO MISMO PARA ORCOS
        for (int i = 0; i < orcos.length; i++) {
            orcos[i] = new Personaje();
            orcos[i].setAtaque((int)((Math.random()*50)+1)); 
            orcos[i].setDefensa((int)((Math.random()*30)+1));
            orcos[i].setVida((int)((Math.random()*200+100-1)+1));
            
            orcos[i].setTipo(Tipo.ORCO);
        }

        for (int i=0 ; i<humanos.length ; i++) {
            int aleatorio;

            aleatorio=(int)((Math.random()*2+1-1)+1);

            if (aleatorio==1) {
                humanos[i].setTipo(Tipo.CABALLERO);
            }

            else {
                humanos[i].setTipo(Tipo.MAGO);
            }
        }
    }

    public void MostrarListas() {
        for (int i=0 ; i<humanos.length ; i++) {
            System.out.print(humanos[i].getNombre()+" "+humanos[i].getTipo()+" | ");
        }

        for (int i=0 ; i<orcos.length ; i++) {
            System.out.print(orcos[i].getNombre()+" "+orcos[i].getTipo()+" | ");
        }
    }

    public void IniciarBatalla() {
        
    }
}
