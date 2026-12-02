package Examen_Unidad3.Ejercicio4.Calculadora;

import java.util.Scanner;

import Examen_Unidad3.Ejercicio4.JAR.MatematicasV1.src.MatematicasV1;
import utilidades.Matematicas;

public class Calculadora {
    private double numero1;
    private double numero2;

    public Calculadora() {}

    public double getNumero1() {
        return numero1;
    }

    public void setNumero1(double numero1) {
        this.numero1 = numero1;
    }

    public double getNumero2() {
        return numero2;
    }

    public void setNumero2(double numero2) {
        this.numero2 = numero2;
    }

    public void Menu() {

        System.out.println("===CALCULADORA===");
        System.out.println("1) Suma");
        System.out.println("2) Resta");
        System.out.println("3) Multiplicacion");
        System.out.println("4) Division");
        System.out.println("5) Potencia");
        System.out.println("6) Raiz");

        System.out.println();

        int seleccion;

        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione la operacion que desea realizar:");

        seleccion=sc.nextInt();

        if (seleccion==1) {
            Calculadora operacion1 = new Calculadora();

            Scanner numero = new Scanner(System.in);

            System.out.println("Elija su primer numero:");
            int numero1=numero.nextInt();

            System.out.println("Elija el segundo numero:");
            int numero2=numero.nextInt();


            operacion1.setNumero1(numero1);
            operacion1.setNumero2(numero2);

            
            System.out.println("La suma resulta:");
            System.out.println(MatematicasV1.Sumar(numero1, numero2));

        }

        // FALTO TIEMPO, EL PROCESO YA ESTA HECHO, SOLO FALTABA REDACTARLO... :(
    }

    public static void main(String[] args) {
        Calculadora calculos = new Calculadora();

        calculos.Menu();
    }
}
