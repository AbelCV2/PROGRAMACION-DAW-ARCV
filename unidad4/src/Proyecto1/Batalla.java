package Proyecto1;

import Proyecto1.Personaje.Tipo;

public class Batalla {
    private Personaje[] humanos = {};

    private Personaje[] orcos = {};

    // AHORA AÑADI ATRIBUTOS PARA LLEVAR LA CUENTA DE LOS PERSONAJES VIVOS

    private int humanosVivos;
    private int orcosVivos;

    public Batalla() {}

    public void CrearListaPersonaje() {
        humanos = new Personaje[10];
        orcos = new Personaje[8];

        // PARA DARLES NOMBRES USARE OTROS DOS ARRAYS PARA DARLES NOMBRES DE MI ELECCION

        String[] nombresHumanos = {"Aragorn", "Gandalf", "Merlin", "Arthur", "Lancelot", "Leonidas", "Percival", "Tristan", "Elric", "Draven"};

        String[] nombresOrcos = {"Thrall", "Garrosh", "Grom", "Azog","Bolg", "Durotan", "Guldan", "Blackhand"};

        // LUEGO DE INICIARLIZAR LOS ARRAYS LE DOY LA CANTIDAD DE PERSONAJES QUE TIENEN A LOS NUEVOS ATRIBUTOS PARA LLEVAR LA CUENTA
        humanosVivos = humanos.length;
        orcosVivos = orcos.length;

        // BUCLE PARA DARLES VALORES
        for (int i = 0; i < humanos.length; i++) {
            humanos[i] = new Personaje();

            humanos[i].setNombre(nombresHumanos[i]); // PARA AÑADIRLE LOS NOMBRES

            humanos[i].setAtaque((int)((Math.random()*51)+50)); // BUCLE PARA DARLES VALORES DE ATAQUE
            humanos[i].setDefensa((int)((Math.random()*21)+20)); // ESTE PARA DARLES DEFENSA
            humanos[i].setVida((int)((Math.random()*201)+100)); // Y ESTE PARA DARLES VIDA
        }

        // EXACTAMENTE LO MISMO PARA ORCOS
        for (int i = 0; i < orcos.length; i++) {
            orcos[i] = new Personaje();

            orcos[i].setNombre(nombresOrcos[i]); // IGUAL PARA ORCOS

            orcos[i].setAtaque((int)((Math.random()*51)+50)); 
            orcos[i].setDefensa((int)((Math.random()*20)+20));
            orcos[i].setVida((int)((Math.random()*201)+100));
            
            orcos[i].setTipo(Tipo.ORCO);
        }

        for (int i=0 ; i<humanos.length ; i++) {
            int aleatorio;

            aleatorio=(int)((Math.random()*2+1-1)+1); //NO QUERIA DARLES DIRECTAMENTE EL ENUM PARA SER MAGO O CABALLERO
            // ASI QUE LO HICE CON UN ALEATORIO

            if (aleatorio==1) {
                humanos[i].setTipo(Tipo.CABALLERO);
            }

            else {
                humanos[i].setTipo(Tipo.MAGO);
            }
        }
    }

    public void MostrarListas() {
        System.out.println("Equipo Humano");
        for (int i=0 ; i<humanos.length ; i++) {
            
            if(humanos[i]!=null) {//SI NO ES NULL, IMPRIMIRA SU NOMBRE Y SU TIPO, PARA DAR INFORMACION DE QUE ESTA VIVO
                System.out.print(humanos[i].getNombre()+" "+humanos[i].getTipo()+" | ");
            }

            else {
                System.out.print("MUERTO | "); // SI ESTA NULL PUES DIRA QUE ESTA MUERTO
            }
        }
        System.out.println();
        System.out.println();

        System.out.println("Equipo Orco");
        for (int i=0 ; i<orcos.length ; i++) {
            
            if(orcos[i]!=null) {
                System.out.print(orcos[i].getNombre()+" "+orcos[i].getTipo()+" | ");
            }

            else {
                System.out.print("MUERTO | ");
            }
        }

        System.out.println();
        System.out.println();

        
    }

    public void Combate(Personaje humano, Personaje orco) {

        int turno;

        while (humano.EstaVivo() && orco.EstaVivo()) {

            turno = (int)(Math.random()*2)+1; // PARA INICIAR EL TURNO DE ALGUNO DE MANERA ALEATORIA

            if (turno==1) { // SI SALE 1 LE TOCA AL ORCO
                humano.Atacar(orco);// SE USA EL METODO PARA ATACAR
            }

            else { // SINO SERA EL TURNO DEL HUMANO
                orco.Atacar(humano);
            }

            System.out.println();
        }

        if (humano.EstaVivo()) { // SE COMPRUEBA SI SIGUE VIVO CON EL METODO BOOLEANO
            System.out.println("Ganador del combate: " + humano.getNombre());
        } //SI EL HUMANO SIGUE VIVO, PUES SERA EL GANADOR

        else { // SINO LO SERA EL ORCO
            System.out.println("Ganador del combate: " + orco.getNombre());
        }
}

    
    public void IniciarBatalla() {

        int posicionHumano; 
        int posicionOrco;


        if(humanosVivos==0 || orcosVivos==0) { // ESTO ES PARA EVITAR UN BUCLE INFINITO, PORQUE SI LLEGAMOS AL FINAL DONDE NO HAY PERSONAJES VIVOS
            // EL BUCLE INTENTARA BUSCAR UNA POSICION SIN NULL, PERO NO LA HABRIA 
            return;
        }


        //posicionHumano=(int)(Math.random()*humanos.length); // TOMAMOS UNA POSICION DE LOS ARRAYS DE HUMANOS PARA LLEVARLO AL COMBATE
        //posicionOrco=(int)(Math.random()*orcos.length); // IGUAL PARA ORCOS

        // LUEGO DE UNAS PRUEBAS PUES CABE EL RIESGO DE TOMAR UNA POSICION QUE TENGA UN NULL
        // ASI QUE LO METI DENTRO DE UN BUCLE

        do {
            posicionHumano=(int)(Math.random()*humanos.length);
        }while(humanos[posicionHumano]==null);


        do {
            posicionOrco = (int)(Math.random()*orcos.length);
        }while(orcos[posicionOrco]==null);

        while(humanosVivos>0 && orcosVivos>0) {
            
            Personaje humano=humanos[posicionHumano];
            // GUARDAMOS LAS REFERENCIAS DE LOS PERSONAJES QUE SE HAN ELEGIDO PARA TRABAJAR CON ELLOS DE MANERA INDEPENDIENTE Y PARA MI ES MAS COMODO ASI
            Personaje orco=orcos[posicionOrco];

            System.out.println("==========COMBATE==========");

            humano.MostrarPersonaje(); // MOSTRAMOS ESTADISTICAS 

            System.out.println("VS");

            orco.MostrarPersonaje(); // MOSTRAMOS ESTADISTICAS TMB

            System.out.println("=============================");

            // AHORA USAREMOS EL METODO DEL COMBATE PARA QUE COMIENCEN A PELEAR

            Combate(humano, orco);

            // AHORA TENEMOS QUE ELIMINAR AL PERSONAJE QUE HA MUERTO DEL ARRA
            if(humano.EstaVivo()) {
                orcos[posicionOrco]=null; // SI EL HUMANO SIGUE VIVO, PUES ELIMINO AL ORCO DANDOLE NULL AL ARRAY DE LOS 
                orcosVivos--; // SI HA MUERTO PUES QUITAMOS 1 A LA CUENTA DE LOS PERSONAJES VIVOS

                // SI EL HUMANO GANO, PUES DEBEMOS BUSCAR UN NUEVO ORCO PARA HACERLO PELEAR
                if(orcosVivos>0) {// BUSCARA OTRO ORCO SI ES QUE ALGUNO SIGUE VIVO
                    do {
                        posicionOrco=(int)(Math.random()*orcos.length);
                    }while(orcos[posicionOrco]==null);
                } 
            }

            else {
                humanos[posicionHumano]=null; // LO MISMO PARA HUMANO
                humanosVivos--; // IGUAL AQUI

                if(humanosVivos>0) {// LO MISMO PARA BUSCAR OTRO HUMANO
                    do {
                        posicionHumano=(int)(Math.random()*humanos.length);
                    }while(humanos[posicionHumano]==null);
                } 
            }
            MostrarListas(); // MOSTRAREMOS LA LISTA PARA VER COMO VAN

            

        
    }
    System.out.println("=FIN DE LA BATALLA=");
    
    if(humanosVivos>0) {
            System.out.println("El equipo de los Humanos han ganado");
    }

    else {
            System.out.println("El equipo de los Orcos han ganado");
    }
}
}
