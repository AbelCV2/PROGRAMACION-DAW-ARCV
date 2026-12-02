package Examen_Unidad3.Ejercicio1;

public class Siniestro {
    
    //ATRIBUTOS
    String cod_siniestro, colision_multiple, adelantamiento_indebido, exceso_velocidad;

    Vehiculo auto;


    // CONSTRUCTOR POR DEFECTO

    public Siniestro() {}

    // CONSTRUCTOR POR PARAMETROS

    public Siniestro(String cod_siniestro, String colision_multiple, String adelantamiento_indebido, String exceso_velocidad) {
        this.cod_siniestro=cod_siniestro;
        this.colision_multiple=colision_multiple;
        this.adelantamiento_indebido=adelantamiento_indebido;
        this.exceso_velocidad=exceso_velocidad;
    }

    public String getCod_siniestro() {
        return cod_siniestro;
    }

    public void setCod_siniestro(String cod_siniestro) {
        this.cod_siniestro = cod_siniestro;
    }

    public String getColision_multiple() {
        return colision_multiple;
    }

    public void setColision_multiple(String colision_multiple) {
        this.colision_multiple = colision_multiple;
    }

    public String getAdelantamiento_indebido() {
        return adelantamiento_indebido;
    }

    public void setAdelantamiento_indebido(String adelantamiento_indebido) {
        this.adelantamiento_indebido = adelantamiento_indebido;
    }

    public String getExceso_velocidad() {
        return exceso_velocidad;
    }

    public void setExceso_velocidad(String exceso_velocidad) {
        this.exceso_velocidad = exceso_velocidad;
    }

    // CONSTRUCTOR POR COPIA

    public Siniestro(Siniestro otra) {
        this.cod_siniestro=otra.getCod_siniestro();
        this.colision_multiple=otra.getColision_multiple();
        this.adelantamiento_indebido=otra.getAdelantamiento_indebido();
        this.exceso_velocidad=otra.getExceso_velocidad();
    }

    public void ImprimirSiniestro() {
        System.out.println("Codigo: "+getCod_siniestro());
        System.out.println("Colision: "+getColision_multiple());
        System.out.println("Adelantamiento: "+getAdelantamiento_indebido());
        System.out.println("Velocidad: "+getExceso_velocidad());

        System.out.println("Carro Involucrado: "+auto.getMatricula());
    }

    public Vehiculo getAuto() {
        return auto;
    }

    public void setAuto(Vehiculo auto) {
        this.auto = auto;
    }

    
}
