package Examen_Unidad3.Ejercicio2;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Juego {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nombre;

        Mago mago1 = new Mago();

        System.out.println("Asigne el nombre del primer Mago:");

        nombre = sc.nextLine();

        mago1.setNombre(nombre);

        mago1.setVida(100);

        Hechizo hechizo1 = new Hechizo();

        hechizo1.setNombre_hechizo("Bola de Fuego");
        hechizo1.setPotencia_ataque(12);

        mago1.setHechizo(hechizo1);

        // ASIGNARLE LA POTENCIA DEL HECHIZO, RANDOM ENTRE 10 Y 30
        int max = 30;
        int min = 10;

        int potencia1 = (int) (Math.random() * (max - min + 1) + min);

        mago1.getHechizo().setPotencia_ataque(potencia1);

        // CREAR COPIA (MAGO 2)

        Mago mago2 = new Mago(mago1);

        mago2.setNombre("Luis");

        Hechizo hechizo2 = new Hechizo();

        hechizo2.setNombre_hechizo("Rafaga de Viento");

        mago2.setHechizo(hechizo2);

        max = 25;
        min = 15;

        int potencia2 = (int) (Math.random() * (max - min + 1) + min);
        mago2.getHechizo().setPotencia_ataque(potencia2);

        // JUEGO -- TURNO
        int turno;

        turno = (int) (Math.random() * (5 - 1 + 1) + 1);

        while (mago1.getVida() > 0 && mago2.getVida() > 0) {
            if (turno == 1) {

                System.out.println("Ataca el Mago: " + mago1.getNombre());

                mago2.RecibirDano(mago1.getHechizo().getPotencia_ataque());
                System.out.println();
                mago2.ImprimirDanoRecibido();
                System.out.println();

                turno = (int) (Math.random() * (5 - 1 + 1) + 1);
            }

            else if (turno == 2) {
                System.out.println("Ataca el Mago: " + mago2.getNombre());

                mago1.RecibirDano(mago2.getHechizo().getPotencia_ataque());
                System.out.println();
                mago1.ImprimirDanoRecibido();
                System.out.println();

                turno = (int) (Math.random() * (5 - 1 + 1) + 1);
            }

            else if (turno > 4) {
                System.out.println();
                System.out.println("Atacan ambos Magos!");
                System.out.println();

                mago2.RecibirDano(mago1.getHechizo().getPotencia_ataque());

                mago1.RecibirDano(mago2.getHechizo().getPotencia_ataque());

                mago1.ImprimirDanoRecibido();
                System.out.println();
                mago2.ImprimirDanoRecibido();
                System.out.println();

                turno = (int) (Math.random() * (5 - 1 + 1) + 1);
            }

            else {
                System.out.println();
                System.out.println("No ha sucedido nada!");
                System.out.println();
                turno = (int) (Math.random() * (5 - 1 + 1) + 1);
            }

        }

        System.out.println("---FIN DEL COMBATE---");

        if (mago1.getVida() > 0) {
            System.out.println("El ganador es " + mago1.getNombre());
            System.out.println("Vida restante: " + mago1.getVida());

        }

        else {
            System.out.println("El ganador es: " + mago2.getNombre());
            System.out.println("Vida restante: " + mago2.getVida());
        }

        try {
            String ruta = "./unidad3/src/Examen_Unidad3/Ejercicio2";
            File archivosalida = new File(ruta, "enfrentamientos.txt");
            PrintWriter statspartida = new PrintWriter(archivosalida);
            // PrintWriter statspartida = new PrintWriter(new
            // File(ruta,"EstadisticasPartida.txt"));
            statspartida.println("---FIN DEL COMBATE---");

            if (mago1.getVida() > 0) {
                statspartida.println("El ganador es " + mago1.getNombre());
                statspartida.println("Hechizo: " + mago1.getHechizo().getNombre_hechizo());

            }

            else {
                statspartida.println("El ganador es: " + mago2.getNombre());
                statspartida.println("Hechizo: " + mago2.getHechizo().getNombre_hechizo());
                statspartida.println();
            }

            statspartida.println("Vida restante del Mago 1( " + mago1.getNombre() + ") fue: " + mago1.getVida());
            statspartida.println();
            statspartida.println("Vida restante del Mago 2( " + mago2.getNombre() + ") fue: " + mago2.getVida());
            statspartida.close();
            System.out.println("===================================");
            System.out.println("El archivo se ha creado con exito");
        } catch (IOException e) {
            System.out.println("Error al crear el archivo " + e.getMessage());
        }
    }
}