package funcionamientoOperaciones;

public class Multiplicacion extends OperacionMatematica{

    public Multiplicacion(double num1,double num2){
        super(num1,num2);
    }

    //Sobreescribe el metodo abstracto y retorna la operacion
    @Override

    public double calcular(){
        return getNum1()*getNum2();
    }

}
