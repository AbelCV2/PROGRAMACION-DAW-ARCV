package Relacion_Ejercicios.Ejercicio7;

public class Ejercicio7 {
    public static void main(String[] args) {
        int[] temas = new int[5];
        boolean[] utilizadas = new boolean[65];
        
        int num;

        do {
            num=(int)(Math.random()*64); //BUCLE QUE GENERA UN NUMERO ENTRE 1 Y 65
            
        }while(utilizadas[num]);


        for(int i=0 ; i<temas.length ; i++) {
                do {
                    num=(int)((Math.random()*64)+1);
                    temas[i]=num;
                }while(utilizadas[num]);
                
                utilizadas[num]=true;
            }


        // IMPRIMIR EL VECTOR ALEATORIO DE LOS TEMAS
        System.out.println("Temas a estudiar:");
        for (int i=0 ; i<temas.length ; i++) {
            
            System.out.print(temas[i]+" ");
        }

        int[] temasEstudiados = {44,11,23,34,35,36,39,50,60,65};

        System.out.println();

        System.out.println();


        System.out.println("Temas estudiados:");
        for (int i=0 ; i<temasEstudiados.length ; i++) {
            
            System.out.print(temasEstudiados[i]+" ");
        }
        System.out.println();
        System.out.println();

        int contador=0;

        for(int i=0 ; i<temas.length ; i++) {
            for (int j=0 ; j<temasEstudiados.length ; j++) {
                if(temas[i]==temasEstudiados[j]) {
                    contador++;
                }
            }
        }

        

        int[] coincidentes = new int[contador];

        for(int i=0 ; i<temas.length ; i++) {
            for (int j=0 ; j<temasEstudiados.length ; j++) {
                if(temas[i]==temasEstudiados[j]) {
                    for(int k=0 ; k<coincidentes.length ; k++) {
                        coincidentes[k]=temas[i];
                    }
                }
            }
        }

        if(contador>0) {
            System.out.print("Enhorabuena. Hay "+contador+" coincidencias: ");
        }

        else {
            System.out.println("Lo siento. No hay coincidencias");
        }

        
        for (int i=0 ; i<coincidentes.length ; i++) {
            System.out.print(coincidentes[i]+" ");
        }
    }
}
