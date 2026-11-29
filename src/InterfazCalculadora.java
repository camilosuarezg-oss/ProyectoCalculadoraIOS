
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;


public class InterfazCalculadora {
    private JPanel pnlPrincipal;
    private JButton btnModo;
    private JButton btnBorrar;
    private JButton btnPorcentaje;
    private JButton btnDividir;
    private JButton btn9;
    private JButton btnMultiplicar;
    private JButton btn4;
    private JButton btn2;
    private JButton btn5;
    private JButton btn6;
    private JButton btnRestar;
    private JButton btn1;
    private JButton btn3;
    private JButton btnSigno;
    private JButton btnIgual;
    private JButton btnComa;
    private JButton btn0;
    private JButton btn7;
    private JButton btn8;
    private JButton btnSumar;
    private JButton btnAC;
    private JLabel lblFecha;
    private JLabel lblPantalla;
    private JPanel pnlBotones;
    private JButton btnHistorial;


    //Colores
    private static final Color NARANJA = new Color(255, 149, 0);
    private static final Color BLANCO = new Color(255, 255, 255);
    private static final Color NEGRO = new Color(0, 0, 0);
    private static final Color GRIS_OSCURO = new Color(51, 51, 51);
    private static final Color GRIS_CLARO = new Color(165, 165, 165);
    private static final Color FONDO_CLARO = new Color(242, 242, 247);
    private static final Color GRIS_MODO_CLARO = new Color(209, 209, 214);

    // Las dos letras de la pantalla: la grande ya viene del formulario,
    // la pequeña la uso cuando el número es muy largo para que no se corte.
    private static final Font FUENTE_PANTALLA = new Font("SansSerif", Font.PLAIN, 52);
    private static final Font FUENTE_PANTALLA_PEQUENA = new Font("SansSerif", Font.PLAIN, 32);


    //Atributos








    //Constructor

    public InterfazCalculadora(){
        Date fecha=new Date();
        System.out.println(fecha);
        SimpleDateFormat formato=new SimpleDateFormat("dd/MM/yyyy hh:mm a ");
        lblFecha.setText(formato.format(fecha));


    }

    public static void main(String[] args) {
        JFrame frameCalculadora=new JFrame("Calculadora");
        frameCalculadora.setContentPane(new InterfazCalculadora ().pnlPrincipal);
        frameCalculadora.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameCalculadora.setSize(350,500);
        frameCalculadora.setVisible(true);
    }

    // Hola prueba


}
