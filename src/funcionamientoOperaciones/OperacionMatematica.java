package funcionamientoOperaciones;
//CLASE PADRE ABSTRACTA: no se puede hacer un new Operacionmatematica
//El objetivo es crear una plantilla para que cada hija extienda de la clase padre

public abstract class OperacionMatematica {


     //Atributos
     private double num1;
     private double num2;

     //getters
     public double getNum1() {
          return num1;
     }

     public double getNum2() {
          return num2;
     }
     //No se necestian setter puesto que una vez ingresados los nums no se busca cambiarlos

     //constructor parametros
     public OperacionMatematica(double num1, double num2) {
          this.num1 = num1;
          this.num2 = num2;
     }

     //metodo abstracto
     public abstract double calcular();

     public void mostrar() {
          System.out.println("Resultado" + calcular());
     }
}

