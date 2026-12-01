package jerarquia;

import excepciones.EntradaInvalidaExcepcion;
import funcionamientoOperaciones.Division;
import funcionamientoOperaciones.Multiplicacion;
import funcionamientoOperaciones.OperacionMatematica;
import funcionamientoOperaciones.Resta;
import funcionamientoOperaciones.Suma;
import historialArchivos.FileManager;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;

public class Controlador {
    private static final int maximoDigitos=9;

    private String textoPantalla;

    private ArrayList<Double> numeros;
    private ArrayList<String>operadores;
    private boolean empezarNumeroNuevo;
    private ArrayList<String> historial;
    private File archivoHistorial;

    public Controlador(){
        numeros=new ArrayList<Double>();
        operadores = new ArrayList<String>();
        limpiar();
        archivoHistorial = new File("src/historialArchivos/historial.txt");
        historial = new ArrayList<String>(FileManager.leerArchivo(archivoHistorial));
    }

    public void limpiar() {
        textoPantalla="0";
        numeros.clear();
        operadores.clear();
        empezarNumeroNuevo=true;
    }

    public String getTextoPantalla() {
        if (operadores.isEmpty()) {
            return textoPantalla;
        }
        String cuenta = "";
        for (int i = 0; i < operadores.size(); i++) {
            cuenta = cuenta + formatearNumero(numeros.get(i)) + " " + operadores.get(i) + " ";
        }
        if (!empezarNumeroNuevo) {
            cuenta = cuenta + textoPantalla;
        }
        return cuenta;
    }
    //Devuelve una copia del historial para que nadie de afuera pueda modificar el hisotrial real
    public ArrayList<String> getHistorial() {
        return new ArrayList<String>(historial);
    }

    public void mostrarError(){
        textoPantalla="Error";
        numeros.clear();
        operadores.clear();
        empezarNumeroNuevo=true;

    }
    //se comprueba la EntradaInvalidaExcepcion: si llega algo que no es un digito o si el numero ya tiene 9 digitos.
    public void agregarDigitos(String digito) throws EntradaInvalidaExcepcion {
        if((digito==null || digito.length()!=1)|| !"0123456789".contains(digito)){
            throw new EntradaInvalidaExcepcion("Solo se pueden ingresar digitos del 0 al 9",digito);
        }
        if(empezarNumeroNuevo||textoPantalla.equals("0")){
            textoPantalla=digito;
            empezarNumeroNuevo=false;
            return;
        }
        if (textoPantalla.equals("-0")){
            textoPantalla="-"+digito;
            return;
        }
        if (contarDigitos(textoPantalla)>=maximoDigitos){
            throw new EntradaInvalidaExcepcion("Solo se puede escribir hasta " + maximoDigitos + "digitos",digito);
        }
        textoPantalla=textoPantalla + digito;

    }

    public void agregarPunto() throws EntradaInvalidaExcepcion{
        if(empezarNumeroNuevo){
            textoPantalla="0.";
            empezarNumeroNuevo=false;
            return;
        }
        if(textoPantalla.contains(".")){
            throw new EntradaInvalidaExcepcion("El numero ya tiene punto decimal." , ",");

        }
        textoPantalla=textoPantalla+".";

    }
    /*
    se capturan 2 excepciones las cuales son: EntradaInvalidaExcepcion si el simbolo fuera diferente a los de suma,resta,etc
    y NumerFormatException: si la pantalla dice "error" (este sale de leerNumeroPantalla).
     */

    public void elegirOperacion(String simbolo) throws EntradaInvalidaExcepcion {

        if(!esOperador(simbolo)){
            throw new EntradaInvalidaExcepcion("La operacion" + simbolo + "no existe", simbolo);
        }

        double numeroActual=leerNumeroPantalla();

        if (operadores.isEmpty()|| !empezarNumeroNuevo){
            numeros.add(numeroActual);
            operadores.add(simbolo);

        }else{
            //si ya habia un operador y no se escribio numero,solo cambio el operador.
            operadores.set(operadores.size()-1, simbolo);
        }
        textoPantalla=formatearNumero(calcularParaPantalla(simbolo));
        empezarNumeroNuevo=true;

    }

    public void calcularResultado()throws EntradaInvalidaExcepcion, ArithmeticException{

        if(operadores.isEmpty()){
            return;
        }

        ArrayList<Double>numerosCuenta=new ArrayList<Double>(numeros);
        ArrayList<String> operadoresCuenta=new ArrayList<String>(operadores);

        if(empezarNumeroNuevo){
            operadoresCuenta.remove(operadoresCuenta.size()-1);
        }else{
            numerosCuenta.add(leerNumeroPantalla());
        }

        if(operadoresCuenta.isEmpty()){

            textoPantalla=formatearNumero(numerosCuenta.get(0));
            numeros.clear();
            operadores.clear();
            empezarNumeroNuevo=true;
            return;

        }
        double resultado= evaluar(numerosCuenta, operadoresCuenta);

        String cuenta = formatearNumero(numerosCuenta.get(0));
        for (int i=0; i<operadoresCuenta.size();i++){
            cuenta = cuenta + " " + operadoresCuenta.get(i) + " " + formatearNumero(numerosCuenta.get(i + 1));
        }
        String registro = "[" + new Date().toString() + "] " + cuenta + " = " + formatearNumero(resultado);


        textoPantalla=formatearNumero(resultado);
        numeros.clear();
        operadores.clear();
        empezarNumeroNuevo=true;

        historial.add(registro);
        FileManager.escribirArchivo(archivoHistorial, historial);
    }
    public void borrarDigito() {
        if (empezarNumeroNuevo) {
            if (operadores.isEmpty()) {
                return;
            }
            operadores.remove(operadores.size() - 1);
            textoPantalla = formatearNumero(numeros.remove(numeros.size() - 1));
            empezarNumeroNuevo = false;
            return;
        }
        textoPantalla = textoPantalla.substring(0, textoPantalla.length() - 1);
        if (textoPantalla.isEmpty() || textoPantalla.equals("-")) {
            textoPantalla = "0";
            empezarNumeroNuevo = true;
        }
    }

    public void cambiarSigno(){

        if (empezarNumeroNuevo && !operadores.isEmpty()){
            textoPantalla= "-0";
            empezarNumeroNuevo = false;
            return;

        }
        double numero = leerNumeroPantalla();
        OperacionMatematica cambio = new Multiplicacion(numero, -1);
        textoPantalla = formatearNumero(cambio.calcular());

    }

    public void calcularPorcentaje() throws EntradaInvalidaExcepcion{
        double numero = leerNumeroPantalla();
        double resultado;

        boolean haySumaORestapendiente =!operadores.isEmpty()
                && (operadores.get(operadores.size() - 1).equals("+") || operadores.get(operadores.size() - 1).equals("-"));

        if (haySumaORestapendiente){

            ArrayList<String> operadoresPrevios = new ArrayList<>(operadores.subList(0,operadores.size()-1));
            double base = evaluar(numeros, operadoresPrevios);
            OperacionMatematica producto = new Multiplicacion(base, numero);
            resultado = new Division(producto.calcular(), 100).calcular();
        } else {
            resultado = new Division(numero, 100).calcular();
        }

        textoPantalla = formatearNumero(resultado);
        empezarNumeroNuevo= false;

    }

    private double evaluar(ArrayList<Double>  listaNumeros, ArrayList<String> listaOperadores)
            throws EntradaInvalidaExcepcion {
        ArrayList<Double> nums = new ArrayList<Double>(listaNumeros);
        ArrayList<String> ops = new ArrayList<String>(listaOperadores);

        int i = 0;
        while (i < ops.size()) {
            String simbolo = ops.get(i);
            if (simbolo.equals("X") || simbolo.equals("÷")) {

                OperacionMatematica operacion = crearOperacion(simbolo, nums.get(i), nums.get(i + 1));
                nums.set(i, operacion.calcular());
                nums.remove(i + 1);
                ops.remove(i);
            } else {
                i++;
            }
        }
        while (!ops.isEmpty()) {
            OperacionMatematica operacion = crearOperacion(ops.get(0), nums.get(0), nums.get(1));
            nums.set(0, operacion.calcular());
            nums.remove(1);
            ops.remove(0);
        }

        return nums.get(0);
    }
    private double calcularParaPantalla(String simboloNuevo) throws EntradaInvalidaExcepcion {

        ArrayList<String> previos = new ArrayList<String>(operadores.subList(0, operadores.size()- 1));

        if (simboloNuevo.equals("+") || simboloNuevo.equals("-")) {
            return evaluar(numeros,previos);

        }

        int inicio = 0;
        for (int i = 0; i < previos.size(); i++) {
            if (previos.get(i).equals("+") || previos.get(i).equals("-")) {
                inicio = i + 1;
            }
        }
    ArrayList<Double> numerosCadena = new ArrayList<Double>(numeros.subList(inicio, numeros.size()));
    ArrayList<String> operadoresCadena = new ArrayList<String>(previos.subList(inicio, previos.size()));
    return evaluar (numerosCadena, operadoresCadena);
}
private boolean esOperador(String simbolo) {
    return simbolo != null && (simbolo.equals("+") || simbolo.equals("-")|| simbolo.equals("X") || simbolo.equals("÷"));
}
private OperacionMatematica crearOperacion(String simbolo,double numero1, double numero2)
        throws EntradaInvalidaExcepcion {
    if (simbolo.equals("+")) {
        return new Suma(numero1, numero2);
    }else if (simbolo.equals("-")){
        return new Resta(numero1, numero2);
    }else if (simbolo.equals("X")){
        return new Multiplicacion(numero1, numero2);
    }else if (simbolo.equals("÷")){
        return new Division(numero1, numero2);
    } else{
        throw new EntradaInvalidaExcepcion("La operacion " + simbolo + "no existe", simbolo);

    }
}

private double leerNumeroPantalla() throws NumberFormatException {
    return Double.parseDouble(textoPantalla);
}

    // Cuento cuántos dígitos tiene el texto, sin contar el signo menos ni el punto.
    private int contarDigitos (String texto){
        return texto.replace("-", "").replace(".", "").length();
    }

    // Convierto un double al texto que se ve en pantalla.
    // Lo necesito porque Java mostraría "8.0" y la calculadora del iPhone muestra "8".
    private String formatearNumero ( double numero){
        // Redondeo a 8 decimales para que no salgan cosas como 0.30000000000000004 (0.1 + 0.2).
        // Solo lo hago con números menores a mil millones para que la multiplicación no se desborde.
        if (Math.abs(numero) < 1000000000) {
            numero = Math.round(numero * 100000000) / 100000000.0;
        }

        // Si el número no tiene decimales lo muestro como entero (con un cast a long).
        if (numero == (long) numero && Math.abs(numero) < 1000000000000000.0) {
            return String.valueOf((long) numero);
        }
        return String.valueOf(numero);
    }
}


