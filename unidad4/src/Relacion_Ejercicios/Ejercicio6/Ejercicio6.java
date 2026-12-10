package Relacion_Ejercicios.Ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        int numeroletras;

        String palabra;

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el texto:");

        palabra=sc.nextLine();


        String palabra2;

        StringBuilder reverso = new StringBuilder(palabra);
        reverso.reverse();


        StringBuilder reverso2 = new StringBuilder(reverso);
        reverso2.reverse();
        

        System.out.println(reverso);


        if (palabra.contains(reverso2)) {
            System.out.println("True");
            System.out.println(palabra.replaceAll("\\s+", ""));
        }


        else {
            System.out.println("False");
        }
    }
}
