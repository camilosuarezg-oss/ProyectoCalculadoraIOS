package funcionamientoOperaciones;

public class Division extends OperacionMatematica{

    public Division(double num1,double num2){
        super(num1,num2);
    }

    //Sobreescribe el metodo abstracto y retorna la operacion
    @Override

    //Se pone la firma del metodo um throws y se llama con un new throw para luego capturarlo (division con 0)
    public double calcular() throws ArithmeticException{
        if(getNum2()==0){
            throw new ArithmeticException("No se puede dividir entre ceritooooooo");
        }
            return getNum1() / getNum2();

    }
}
