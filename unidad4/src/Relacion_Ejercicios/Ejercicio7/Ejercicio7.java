package Relacion_Ejercicios.Ejercicio7;

public class Ejercicio7 {
    
    // ESTO ES PARA ORDENAR EL VECTOR DE COINCIDENCIAS

    public static int[] ordenacionShell(int vec[]){
                int cont=0;
                final int N=vec.length; 
                int k=N/2;
                   while (k>=1){ 
                     for (int i = 0; i < k; i++){
                       //para cada subvector recorremos sus elementos
                       for (int j = k+i; j < N; j+= k)
                       {
                         int v = vec[j];
                         int n = j - k;
                         while (n>=0&& vec[n] >v){
                           vec[n + k] = vec[n];
                           n-=k;
                         }
                         vec[n + k] = v;
                       } 
                     } 
                   //obtenemos un nuevo salto
                   k /= 2;
                   
                   } 
                   return vec;
        }
        
        public static void imprimirVector(int vec[]){
                for(int i=0;i<vec.length;i++){
                        System.out.print(vec[i]+" ");
                }
            }
    
    public static void main(String[] args) {
        int[] temas = new int[5];
        boolean[] utilizadas = new boolean[66];
        
        int num;

        do {
            num=(int)((Math.random()*64)+1); //BUCLE QUE GENERA UN NUMERO ENTRE 1 Y 65
            
        }while(utilizadas[num]);


        for(int i=0 ; i<temas.length ; i++) {
                do {
                    num=(int)((Math.random()*65)+1);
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

        int k=0;

        for(int i=0 ; i<temas.length ; i++) {
            for (int j=0 ; j<temasEstudiados.length ; j++) {
                if(temas[i]==temasEstudiados[j]) {
                        coincidentes[k]=temas[i];
                        k++;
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

        System.out.println();
        // YA TENGO EL VECTOR CON LAS COINCIDENCIAS AHORA FALTA ORDENARLO

        ordenacionShell(coincidentes);
        System.out.println();
        System.out.print("Coincidencias Ordenadas: ");
        imprimirVector(coincidentes);
    }
}