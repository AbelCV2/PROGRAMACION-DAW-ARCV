package Relacion_Ejercicios.Ejercicio1;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio1 {
    int limite;
    int[] vector = new int[limite];




    public Ejercicio1(int limite, int[] vector) {
        this.limite=limite;
        this.vector=vector;
    }

    public void Push() {
        // limite=limite+1;

        // vector[limite]=(int)((Math.random()*100));

        // for(int i=0 ; i<vector.length ; i++) {
        //     System.out.print(vector[i]+" ");
        // }

        int[] vectornuevo = Arrays.copyOf(vector, limite+1);

        vectornuevo[vectornuevo.length-1]=(int)(Math.random()*100);

        for(int i=0 ; i<vectornuevo.length ; i++) {
            System.out.print(vectornuevo[i]+" ");
        }
    }

    public void Pop() {
        // limite=limite-1;

        // for(int i=0 ; i<vector.length ; i++) {
        //     System.out.print(vector[i]+" ");
        // }

        int[] vectornuevo1 = Arrays.copyOf(vector, limite-1);

        for (int i=0 ; i<vectornuevo1.length ; i++) {
            System.out.print(vectornuevo1[i]+" ");
        }
    }

    public static void main(String[] args) {
        int limite;
        

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el limite del vector:");

        limite=sc.nextInt();

        int[] vector = new int[limite];

        for(int i=0 ; i<vector.length ;i++) {
            vector[i]=(int)(Math.random()*100);
        }

        Ejercicio1 pila = new Ejercicio1(limite, vector);

        System.out.println("PUSH");

        pila.Push();

        System.out.println();

        System.out.println("POP");

        pila.Pop();
    }
}