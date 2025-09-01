package ActProc5;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.JOptionPane;
/*
    Escribir un programa que permita calcular el perímetro y la superficie de distintas figuras geométricas
    (Círculos, triángulos (ojo), rectángulos, cuadrados, heptagono y octógono) mediante procedimientos.
    Crear un menú que permita seleccionar la figura y de acuerdo a la selección llamar a los procedimientos
    para el calculo correspondiente.
    Para los métodos deben utilizar distintos tipos de retorno void, float, double, según corresponda al llamado del método.  Controlar el ingreso de datos por teclado utilizando control de excepciones.   
 */
// Input --> Solicitar mendiante menu al usuario la operatoria a calcular.
// Leer mediante metodo el valor inicial
// Proceso --> Mediante el tipo de figura a calcular utilizar el valor definido para cada metodo.
// Expresar los resultados.

public class Actividad_1 {
    public static void main(String[] args) {
        int valor = 0;
        Boolean pregunta = true;
        valor = intro();
        while (pregunta) {
            valor = menu(valor);
            menuC(valor);
            pregunta = pregunta();
        }
    }
    // Pregunta
    static public Boolean pregunta() {
        String pregunta;
        Boolean resp = true;
        pregunta = JOptionPane.showInputDialog(null, "Continuamos la conversion? | S | - | N | ");
        if (pregunta.equalsIgnoreCase("S")) {
            resp = true;
        } else
            resp = false;
        return resp;
    }
    // Menu Intro
    static public int intro() {
        int valor = 0;
        Boolean eValor = true;
        while (eValor) {
            try {
                valor = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "Bienvenidos al sistema de Conversion" + "\n 1 - Iniciar conversion" + "\n 2 - Salir",
                        "Sistema de Conversion", 2));
                        eValor = false;       
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                eValor = true;
            }
        }
        return valor;
    }
    // | Menu Conversion|
    static public int menu(int x) {
        int valor = x;
        Boolean eValor = true;
        if (valor != 2) {
            while (eValor) {
                try {
                    valor = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingresa la figura a calcular" + "\n | 1 - Circulo |" + "\n | 2 - Triagulo |" +"\n | 3 - Rectangulo |" + "\n | 4 - Cuadrado |" + "\n | 5 - Heptagono |"
                + "\n | 6 - Octagono |","Sistema de Conversion", 2)); 
                eValor = false;
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                    eValor = true;
                }
            }
        }
        return valor;
    }
    // Switch Conversion
    static public float menuC(int x) {
        int valor = x, valorA = 0, valorB = 0, valorC = 0;
        Boolean eValor = true;
        switch (valor) {
            case 1:
                while (eValor) {
                    try {
                        valor = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Ingresa el radio(x) para calcular el P / m²", "Sistema de Conversion", 2));
                                eValor = false;
                            } catch (Exception e) {
                                JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                                eValor = true;
                            }
                        }
                        circulo(valor);
                        break;
            case 2:
                while (eValor) {
                    try {
                        valorA = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el valor del 1er lado: ",
                                "Sistema de Conversion", 2));
                        valorB = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el valor del 2do lado: ",
                                "Sistema de Conversion", 2));
                        valorC = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el valor del 3er lado: ",
                                "Sistema de Conversion", 2));
                                eValor = false;
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                        eValor = true;
                    }
                }
                triangulo(valorA, valorB, valorC);
                break;
            case 3:
                while (eValor) {
                    try {
                        valorA = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el valor de la Base: ", "Sistema de Conversion", 2));
                        valorB = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el valor de la Altura: ","Sistema de Conversion", 2));
                        eValor = false;
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                        eValor = true;
                    }
                }
                rectangulo(valorA, valorB);
                break;
            case 4:
                while (eValor) {
                    try {
                        valor = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingresa el valor de un lado para calcular el P / m²", "Sistema de Conversion", 2));
                        eValor = false;
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                        eValor = true;
                    }
                }
                cuadrado(valor);
                break;
            case 5:
                while (eValor) {
                    try {
                        valor = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingresa la longitud para calcular el P / m²", "Sistema de Conversion", 2));
                        eValor = false;
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                        eValor = true;
                    }
                }
                heptagono(valor);
                break;
            case 6:
                while (eValor) {
                    try {
                        valor = Integer.parseInt(JOptionPane.showInputDialog(null,"Ingresa la longitud para calcular el P / m²", "Sistema de Conversion", 2));
                        eValor = false;
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error en el dato ingresado... Reintentar","!Error!",2);
                        eValor = true;
                    }
                }
                octagono(valor);
                break;
            default:
                break;
        }
        return valor;
    }
    // octagono Calc
    static public void octagono(int x) {
        int valor = x, perim = 0;
        double area;
        perim = valor * 8;
        area = 2 * 2.4142 * Math.pow(valor, 2);
        BigDecimal bd = new BigDecimal(area).setScale(2, RoundingMode.HALF_UP);
        JOptionPane.showMessageDialog(null, "El perimetro de un rectangulo es: " + perim + " y su superficie es: " + bd,
                "Sistema de Conversion", 2);
    }
    // heptagono Calc
    static public void heptagono(int x) {
        int valor = x, perim = 0;
        double area, tan;
        perim = valor * 7;
        tan = valor / (2 * (Math.tan(Math.PI / 7)));
        area = (perim * tan) / 2;
        BigDecimal bd = new BigDecimal(area).setScale(2, RoundingMode.HALF_UP);
        JOptionPane.showMessageDialog(null, "El perimetro de un rectangulo es: " + perim + " y su superficie es: " + bd,
                "Sistema de Conversion", 2);
    }
    // Metodo Cuadrado Calc
    static public void cuadrado(int x) {
        int base = 0, superf = 0, perim = 0;
        base = x;
        superf = base * base;
        perim = 4 * base;
        JOptionPane.showMessageDialog(null,
                "El perimetro de un rectangulo es: " + perim + " y su superficie es: " + superf,
                "Sistema de Conversion", 2);
    }
    // Metodo Rectangulo Calc
    static public void rectangulo(int x, int y) {
        int base = 0, altura = 0, perim = 0, superf = 0;
        base = x;
        altura = y;
        superf = base * altura;
        perim = 2 * (base + altura);
        JOptionPane.showMessageDialog(null,
                "El perimetro de un rectangulo es: " + perim + " y su superficie es: " + superf,
                "Sistema de Conversion", 2);
    }
    // Metodo triangulo Calc
    static public void triangulo(int x, int y, int z) {
        int valorA = 0, valorB = 0, valorC = 0, suma = 0, formulaH = 0;
        Double resultado;
        valorA = x;
        valorB = y;
        valorC = z;
        suma = valorA + valorB + valorC;
        formulaH = suma / 2;
        formulaH *= ((formulaH - valorA) * (formulaH - valorB) * (formulaH - valorC));
        resultado = Math.sqrt(formulaH);
        BigDecimal bd = new BigDecimal(resultado).setScale(2, RoundingMode.HALF_UP);
        JOptionPane.showMessageDialog(null,
                "El perimetro del triangulo es: " + (byte) suma + " y su superficie es: " + bd, "Sistema de Conversion",
                2);
    }
    // Metodo Circulo Calc
    static public void circulo(int x) {
        int valor = 0;
        double perim, superficie;
        valor = x;
        perim = (Math.PI * (valor * valor));
        superficie = 2 * (valor * Math.PI);
        BigDecimal bd = new BigDecimal(perim).setScale(2, RoundingMode.HALF_UP);
        BigDecimal bs = new BigDecimal(superficie).setScale(2, RoundingMode.HALF_UP);
        JOptionPane.showMessageDialog(null, "El perimetro es: " + bd + " y su superficie es: " + bs,
                "Sistema de Conversion", 2);
    }
    // ----------------------------Fin------------------------------------//
}
