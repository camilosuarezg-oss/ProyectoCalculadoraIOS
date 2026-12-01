package excepciones;

//Excepcion propia para las entradas que la calculadora no acepta:
/*
 -un digito que no es del 0 al 9
 -mas de 9 digitos en un numero
 -un segunddo punto decimal
 -un operador que no existe
 */

 //Hereda de Exception ,entonces es "checked": Java obliga a atraparla o a ponerla en throws.
 //se lanza en el Controlador y se atrapa en InterfazCalculadora.presionarBoton().


public class EntradaInvalidaExcepcion extends Exception {

    //Atributo

    private String entradaRechazada;


    //Constructor
    public EntradaInvalidaExcepcion(String message, String entradaRechazada) {
        super(message);
        this.entradaRechazada=entradaRechazada;

    }
    //getter
    public String getEntradaRechazada() {
        return entradaRechazada;
    }


}
