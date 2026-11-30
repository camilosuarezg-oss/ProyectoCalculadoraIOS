
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import excepciones.EntradaInvalidaExcepcion;
import jerarquia.Controlador;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
    private JButton btnPunto;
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
    private Controlador controlador;

    // Me dice en que modo esta la ventana. empieza en oscuro
    private boolean modoOscuro;

    //cambio de color de botones por agrupacion de color
    private ArrayList<JButton> botonesNumero;
    private ArrayList<JButton> botonesFuncion;
    private ArrayList<JButton> botonesOperacion;


    //Constructor
    public InterfazCalculadora() {
        controlador = new Controlador();
        modoOscuro = true;
        botonesNumero = new ArrayList<JButton>();
        botonesFuncion = new ArrayList<JButton>();
        botonesOperacion = new ArrayList<JButton>();

        //Funciones (gris, claro)
        conectarBoton(btnAC, botonesFuncion);
        conectarBoton(btnSigno, botonesFuncion);
        conectarBoton(btnPorcentaje, botonesFuncion);
        conectarBoton(btnBorrar, botonesFuncion);

        //Operaciones (naranja)
        conectarBoton(btnDividir, botonesOperacion);
        conectarBoton(btnMultiplicar, botonesOperacion);
        conectarBoton(btnRestar, botonesOperacion);
        conectarBoton(btnSumar, botonesOperacion);
        conectarBoton(btnIgual, botonesOperacion);

        //Numeros y punto (gris oscuro)
        conectarBoton(btn0, botonesNumero);
        conectarBoton(btn1, botonesNumero);
        conectarBoton(btn2, botonesNumero);
        conectarBoton(btn3, botonesNumero);
        conectarBoton(btn4, botonesNumero);
        conectarBoton(btn5, botonesNumero);
        conectarBoton(btn6, botonesNumero);
        conectarBoton(btn7, botonesNumero);
        conectarBoton(btn8, botonesNumero);
        conectarBoton(btn9, botonesNumero);
        conectarBoton(btnPunto, botonesNumero);

        //histotial con color de numeros pero con evento individual
        botonesNumero.add(btnHistorial);
        btnHistorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarHistorial();
            }
        });
        btnModo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarModo();
            }
        });

        aplicarTema();
        actualizarPantalla();
    }

    public JPanel getPnlPrincipal() {
        return pnlPrincipal;
    }


    private void conectarBoton(JButton boton, ArrayList<JButton> grupo) {
        final String texto = boton.getText();
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                presionarBoton(texto);
            }
        });
        grupo.add(boton);
    }


    private void presionarBoton(String texto) {
        try {
            if ("0123456789".contains(texto)) {
                controlador.agregarDigitos(texto);
            } else if (texto.equals(".")) {
                controlador.agregarPunto();
            } else if (texto.equals("AC")) {
                controlador.limpiar();
            } else if (texto.equals("+/-")) {
                controlador.cambiarSigno();
            } else if (texto.equals("%")) {
                controlador.calcularPorcentaje();
            } else if (texto.equals("⌫")) {
                controlador.borrarDigito();
            } else if (texto.equals("=")) {
                controlador.calcularResultado();
            } else {
                controlador.elegirOperacion(texto);
            }
            actualizarPantalla();

        } catch (ArithmeticException e) {
            controlador.mostrarError();
            actualizarPantalla();
            JOptionPane.showMessageDialog(pnlPrincipal, e.getMessage(), "Error matematico", JOptionPane.ERROR_MESSAGE);

        } catch (NumberFormatException e) {
            controlador.mostrarError();
            actualizarPantalla();
            JOptionPane.showMessageDialog(pnlPrincipal, "la pantalla no tiene un numero valido. Presiona AC para Empezar de nuevo", "Error de formato", JOptionPane.WARNING_MESSAGE);

        } catch (EntradaInvalidaExcepcion e) {
            actualizarPantalla();
            JOptionPane.showMessageDialog(pnlPrincipal, e.getMessage(), "Entrada invalida", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void mostrarHistorial() {
        ArrayList<String> lista = controlador.getHistorial();
        actualizarFecha();
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(pnlPrincipal, "Todavia no hay operaciones en el historial.", "Historial", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int inicio = Math.max(0, lista.size() - 20);
        String texto = "Ultimas operaciones (" + lista.size() + " en total):\n\n";
        for (
                int i = inicio; i < lista.size(); i++) {
            texto = texto + lista.get(i) + "\n";
        }
        JOptionPane.showMessageDialog(pnlPrincipal, texto, "Historial", JOptionPane.INFORMATION_MESSAGE);

    }

    private void cambiarModo () {
        modoOscuro = !modoOscuro;
        aplicarTema();
        actualizarFecha();
    }

    private void aplicarTema(){
        Color fondo;
        Color texto;
        Color fondoNumero;
        Color textoNumero;
        Color fondoFuncion;

        if (modoOscuro){
            fondo = NEGRO;
            texto = BLANCO;
            fondoNumero = GRIS_OSCURO;
            textoNumero = BLANCO;
            fondoFuncion = GRIS_CLARO;
            btnModo.setText("claro");
        }else {
            fondo = FONDO_CLARO;
            texto = NEGRO;
            fondoNumero = BLANCO;
            textoNumero = NEGRO;
            fondoFuncion = GRIS_MODO_CLARO;
            btnModo.setText("oscuro");
        }

        pnlPrincipal.setBackground(fondo);
        pnlBotones.setBackground(fondo);
        lblFecha.setForeground(texto);
        lblPantalla.setForeground(texto);

        for(int i = 0; i< botonesNumero.size(); i++){
            pintarBoton(botonesNumero.get(i), fondoNumero, textoNumero);

        }
        for(int i=0; i<botonesFuncion .size(); i++){
            pintarBoton(botonesFuncion.get(i), fondoFuncion, NEGRO);
        }
        for(int i=0; i<botonesOperacion.size(); i++){
            pintarBoton(botonesOperacion.get(i), NARANJA,BLANCO);

        }
        pintarBoton(btnModo, fondoFuncion,NEGRO);
    }

    //
    private void pintarBoton (JButton boton, Color fondo, Color letra){
        boton.setBackground(fondo);
        boton.setForeground(letra);
    }
    private void actualizarPantalla(){
        String texto=controlador.getTextoPantalla();
        if(texto.length()>18){
            texto =texto.substring(texto.length()-18);
        }
        if(texto.length()>9){
            lblPantalla.setFont(FUENTE_PANTALLA_PEQUENA);
        }else{
            lblPantalla.setFont(FUENTE_PANTALLA);
        }
        lblPantalla.setText(texto);
        actualizarFecha();

    }











    private void actualizarFecha(){
        Date fecha=new Date();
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
