package ArraysDinamicos;

import java.util.Scanner;

public class Actividad8 {
    public static void main(String[] args) {
        // SOLICITAR X

        int valorX;
        String nombres;

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el valor de X:");

        valorX=sc.nextInt()+1;

        System.out.println();
        
        
        String[] nombresAlumnos = new String[valorX];

        int[][] matriz = new int[valorX][3];


        // PEDIR NOMBRES 
        System.out.println("Introduzca los nombres de los alumnos:");
        
        for(int i=0 ; i<nombresAlumnos.length ; i++) {
            nombres=sc.nextLine();
            nombresAlumnos[i]=nombres;
        }
        
        // PEDIR NOTAS
        int notas;
        System.out.println("Introduzca las notas:");
        for(int i=0 ; i<matriz.length ; i++) {
            for(int j=0 ; j<matriz[i].length ; j++){
                notas=sc.nextInt();
                matriz[i][j]=notas;
            }
        }

        for (int i=0 ; i<matriz.length ; i++) {
            for (int j=0 ; j<matriz[i].length ; j++) {
                System.out.println(matriz[i][j]+" | ");
            }
        }

        // System.out.println(nombresAlumnos[0]);
        // System.out.println(nombresAlumnos[1]);
        // System.out.println(nombresAlumnos[2]);
        // System.out.println(nombresAlumnos[3]);

        // System.out.println();

        // System.out.println(matriz[0][0]);
        // System.out.println(matriz[0][1]);
        // System.out.println(matriz[0][2]);
        //System.out.println(matriz[0][3]);
        
    }


}
