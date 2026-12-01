package Relacion_Ejercicios.Ejercicio8;

import java.io.BufferedReader;
//import com.opencsv.CSVReader;
//import com.opencsv.exceptions.CsvValidationException;
import java.io.FileReader;
import java.io.IOException;
// import java.nio.Buffer;
// import java.util.ArrayList;
// import java.util.List;

public class FicheroCSV {
    
//     public static void main(String[] args) {
//         List<Persona> listaPersona = new ArrayList<>();
//         try (CSVReader reader = new CSVReader(new FileReader("./unidad3/src/Relacion_Ejercicios/Ejercicio8/Personas.csv"))) {
//             String[] fila;
//             boolean esPrimeraLinea=true;

//             while ((fila = reader.readNext()) != null) {
//                 for(String celda : fila) {
//                     //System.out.println(celda+" | ");

//                     if(esPrimeraLinea) {
//                         esPrimeraLinea=false;
//                         continue;
//                     }

//                     String[] datos=fila.split(";");
//                 }

//                 System.out.println();
//             }
//         }catch (IOException | CsvValidationException e) {
//             e.printStackTrace();
//         }
//     }

    public static void main(String[] args) {
        
        //CREAR LA PERSONA

        Persona p1 = new Persona();

        try{
            // ABRIMOS EL FICHERO CSV
            BufferedReader br = new BufferedReader(new FileReader("./unidad3/src/Relacion_Ejercicios/Ejercicio8/Personas.csv"));

            String linea;

            // LEEMOS EL FICHERO LINEA POR LINEA

            while((linea=br.readLine()) != null ) {

                // EXTRAEMOS EL NOMBRE
                int posicion1 = linea.indexOf(";"); // LE ASIGNAMOS A POSICION1 EL NUMERO DE POSICION DONDE SE ENCUENTRA EL ;
                // POR EJEMPLO: A B E L ; R O D R I G O ; --> LA POSICION DEL ; SERIA 4 (EMPEZAMOS POR 0) A(0) B(1) E(2) L(3) ;(4)
                p1.setNombre(linea.substring(0, posicion1)); // ESTE SUBSTRING LE DICE QUE LEA LOS CARACTERES DESDE LA POSICION 0, OSEA A, HASTA LA POSICION1, QUE ES DONDE ESTA EL ;

                // ELIMINAMOS EL NOMBRE DE LA LINEA


                // Y AHORA PARA PODER SEGUIR AVANZANDO Y NO EQUIVOCARNOS Y LEER EL ; ANTERIOR LE ASIGNAMOS A LINEA UN NUEVO COMIENZO CON ESTO:
                linea = linea.substring(posicion1+1);

                // LE DECIMOS A "LINEA" QUE AHORA SU INICIO SERA LUEGO DEL ; ---> A B E L ;(4) R(5) --> "LINEA" EMPEZARIA AHORA POR LA R

                // EXTRAEMOS LA EDAD

                // Y REPETIMOS TODO EL PROCESO PARA LEER TODO LOS VALORES Y ASIGNARLOS A LOS ATRIBUTOS

                int posicion2 = linea.indexOf(";");
                p1.setEdad(Integer.parseInt(linea.substring(0, posicion2)));

                // ELIMINAMOS LA EDAD DE LA LINEA

                linea = linea.substring(posicion2+1);

                // EXTRAEMOS EL TELEFONO
                int posicion3 = linea.indexOf(";");
                p1.setTelefono(linea.substring(0,posicion3));

                // ELIMINAMOS EL TELEFONO DE LA LINEA

                linea = linea.substring(posicion3+1);

                // EXTRAEMOS LA POBLACION

                p1.setPoblacion(linea);

                // Y COMO YA NO VAMOS A EXTRAER MAS DATOS, PUES YA NO LE ASIGNAMOS A "LINEA" UN NUEVO COMIENZO



                // MOSTRAR DATOS

                p1.mostrarDatos();

                System.out.println("=====================");
            }

            // AHORA CERRAMOS EL BUFFERREADER
            br.close();

        }catch(IOException e) {
            System.out.println("Error al leer el fichero ");
        }
    }
 }

// INTENTE UTLIZAR UNA LIBRERIA CAPAZ DE LEER LOS ARCHIVOS CSV, PERO NO PUDE INTERPRETARLO BIEN.... (APRENDER MAS ADELANTE)
