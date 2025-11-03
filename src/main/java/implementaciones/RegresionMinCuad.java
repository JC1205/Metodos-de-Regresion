/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

/**
 *
 * @author jpdl2
 */
public class RegresionMinCuad {
    
    /**
     * Despliega una tabla con las coordenadas de los puntos
     * @param puntos Arreglo bidimensional con las coordenadas (x, y) de los puntos
     * @return String con la tabla formateada
     */
    public static String despliegaPuntos(double[][] puntos) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n┌────────────┬────────────┐\n");
        sb.append("│     x      │     y      │\n");
        sb.append("├────────────┼────────────┤\n");
        
        for (double[] punto : puntos) {
            sb.append(String.format("│ %10.6f │ %10.6f │\n", punto[0], punto[1]));
        }
        
        sb.append("└────────────┴────────────┘\n");
        return sb.toString();
    }
    
    /**
     * Obtiene los coeficientes del polinomio de grado n que mejor se ajusta a los puntos
     * @param puntos Arreglo bidimensional con las coordenadas de los puntos
     * @param n Grado del polinomio
     * @return Arreglo con los coeficientes del polinomio [a0, a1, a2, ..., an]
     */
    public static double[] regresionPolinomial(double[][] puntos, int n) {
        int m = puntos.length;
        double[] sx = new double[2 * n + 1];
        double[] sxy = new double[n + 1];
        
        creaSumatorias(puntos, sx, sxy, n);
        
        double[][] ms = creaMatrizSumatorias(sx, sxy, n);
        
        return SolucionEcuaciones.gaussJordan(ms);
    }
    
    /**
     * Calcula las sumatorias necesarias para la regresion polinomial
     * Calcula: Σ(x^0), Σ(x^1), Σ(x^2), ..., Σ(x^2n)
     * y Σ(y), Σ(xy), Σ(x²y), ..., Σ(x^n*y)
     * @param puntos Arreglo con los puntos
     * @param sx Arreglo donde se almacenan las sumatorias de x^i
     * @param sxy Arreglo donde se almacenan las sumatorias de y*x^i
     * @param n Grado del polinomio
     */
    public static void creaSumatorias(double[][] puntos, double[] sx, double[] sxy, int n) {
        int m = puntos.length;
        
        for (int i = 0; i < 2 * n + 1; i++) {
            sx[i] = 0;
        }
        for (int i = 0; i < n + 1; i++) {
            sxy[i] = 0;
        }
        
        for (int i = 0; i < m; i++) {
            double x = puntos[i][0];
            double y = puntos[i][1];
            
            double xPow = 1.0;
            for (int j = 0; j <= 2 * n; j++) {
                sx[j] += xPow;
                xPow *= x;
            }
            
            xPow = 1.0;
            for (int j = 0; j <= n; j++) {
                sxy[j] += y * xPow;
                xPow *= x;
            }
        }
    }
    
    /**
     * Genera la matriz ampliada del sistema de ecuaciones normales
     * @param sx Arreglo con las sumatorias de x^i
     * @param sxy Arreglo con las sumatorias de y*x^i
     * @param n Grado del polinomio
     * @return Matriz ampliada del sistema
     */
    public static double[][] creaMatrizSumatorias(double[] sx, double[] sxy, int n) {
        double[][] ms = new double[n + 1][n + 2];
        
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                ms[i][j] = sx[i + j];
            }
            ms[i][n + 1] = sxy[i];
        }
        
        return ms;
    }
    
    /**
     * Despliega el polinomio de grado n
     * @param a Arreglo con los coeficientes del polinomio
     * @return String con el polinomio formateado
     */
    public static String despliegaPolinomio(double[] a) {
        StringBuilder sb = new StringBuilder();
        int n = a.length - 1;

        sb.append("\nPolinomio de grado ").append(n).append(":\n");
        sb.append("y = ");

        for (int i = 0; i < a.length; i++) {
            // Para el primer termino, siempre se muestra el valor
            if (i == 0) {
                sb.append(String.format("%.6f", a[i]));
            } else {

                if (a[i] >= 0) {
                    sb.append(" + ").append(String.format("%.6f", a[i]));
                } else {
                    sb.append(" - ").append(String.format("%.6f", Math.abs(a[i])));
                }

                if (i == 1) {
                    sb.append("x");
                } else {
                    sb.append("x^").append(i);
                }
            }
        }

        sb.append("\n");
        return sb.toString();
    }
    
    /**
     * Despliega una tabla con las coordenadas de los puntos para regresion lineal multiple
     * @param puntos Arreglo con los puntos [x1, x2, ..., xn, y]
     * @return String con la tabla formateada
     */
    public static String despliegaPuntosRLM(double[][] puntos) {
        if (puntos.length == 0) return "";
        
        int n = puntos[0].length - 1;
        StringBuilder sb = new StringBuilder();
        
        sb.append("\n┌");
        for (int i = 0; i < n + 1; i++) {
            sb.append("────────────┬");
        }
        sb.setCharAt(sb.length() - 1, '┐');
        sb.append("\n│");
        
        for (int i = 0; i < n; i++) {
            sb.append(String.format("    x%-2d     │", i + 1));
        }
        sb.append("     y      │\n");
        
        sb.append("├");
        for (int i = 0; i < n + 1; i++) {
            sb.append("────────────┼");
        }
        sb.setCharAt(sb.length() - 1, '┤');
        sb.append("\n");
        
        for (double[] punto : puntos) {
            sb.append("│");
            for (double val : punto) {
                sb.append(String.format(" %10.6f │", val));
            }
            sb.append("\n");
        }
        
        sb.append("└");
        for (int i = 0; i < n + 1; i++) {
            sb.append("────────────┴");
        }
        sb.setCharAt(sb.length() - 1, '┘');
        sb.append("\n");
        
        return sb.toString();
    }
    
    /**
     * Obtiene los coeficientes de la funcion lineal multiple
     * @param puntos Arreglo con los puntos [x1, x2, ..., xn, y]
     * @return Arreglo con los coeficientes [a0, a1, a2, ..., an]
     */
    public static double[] regresionLinealMultiple(double[][] puntos) {
        double[][] ms = creaMatrizSumatoriasRLM(puntos);
        return SolucionEcuaciones.gaussJordan(ms);
    }
    
    /**
     * Crea la matriz ampliada del sistema de ecuaciones normales para RLM
     * @param puntos Arreglo con los puntos [x1, x2, ..., xn, y]
     * @return Matriz ampliada del sistema
     */
    public static double[][] creaMatrizSumatoriasRLM(double[][] puntos) {
        int m = puntos.length;
        int n = puntos[0].length - 1;
        
        double[][] ms = new double[n + 1][n + 2];
        
        ms[0][0] = m;
        
        for (int j = 0; j < n; j++) {
            double sum = 0;
            for (int i = 0; i < m; i++) {
                sum += puntos[i][j];
            }
            ms[0][j + 1] = sum;
            ms[j + 1][0] = sum;
        }
        
        double sumY = 0;
        for (int i = 0; i < m; i++) {
            sumY += puntos[i][n];
        }
        ms[0][n + 1] = sumY;
        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                double sum = 0;
                for (int k = 0; k < m; k++) {
                    sum += puntos[k][i - 1] * puntos[k][j - 1];
                }
                ms[i][j] = sum;
            }
        }
        
        for (int i = 1; i <= n; i++) {
            double sum = 0;
            for (int k = 0; k < m; k++) {
                sum += puntos[k][i - 1] * puntos[k][n];
            }
            ms[i][n + 1] = sum;
        }
        
        return ms;
    }
    
    /**
     * Despliega la funcion lineal multiple
     * @param a Arreglo con los coeficientes
     * @return String con la funcion formateada
     */
    public static String despliegaFuncionLineal(double[] a) {
        StringBuilder sb = new StringBuilder();
        int n = a.length - 1;

        sb.append("\nFuncion lineal de ").append(n).append(" variable");
        if (n > 1) sb.append("s");
        sb.append(":\n");
        sb.append("y = ");


        sb.append(String.format("%.6f", a[0]));

        for (int i = 1; i < a.length; i++) {
            if (a[i] >= 0) {
                sb.append(" + ").append(String.format("%.6f", a[i]));
            } else {
                sb.append(" - ").append(String.format("%.6f", Math.abs(a[i])));
            }
            sb.append("x").append(i);
        }

        sb.append("\n");
        return sb.toString();
    }
    
    /**
     * Calcula los coeficientes de la regresión lineal simple y = a0 + a1x
     * @param puntos Arreglo bidimensional con las coordenadas (x, y)
     * @return Arreglo con los coeficientes [a0, a1]
     */
    public static double[] regresionLinealSimple(double[][] puntos) {
        int n = puntos.length;
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;

        for (double[] p : puntos) {
            double x = p[0];
            double y = p[1];
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
        }

        double denom = n * sumX2 - sumX * sumX;
        if (Math.abs(denom) < 1e-12)
            throw new ArithmeticException("No se puede calcular la regresion: denominador cercano a cero");

        double a1 = (n * sumXY - sumX * sumY) / denom;
        double a0 = (sumY - a1 * sumX) / n;

        return new double[]{a0, a1};
    }

    /**
     * Despliega el resultado de la regresión lineal simple
     * @param a Arreglo con los coeficientes [a0, a1]
     * @return String con la ecuación formateada
     */
    public static String despliegaFuncionLinealSimple(double[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nRegresion Lineal Simple:\n");
        sb.append("y = ");
        sb.append(String.format("%.6f", a[0]));
        if (a[1] >= 0) {
            sb.append(" + ").append(String.format("%.6f", a[1])).append("x");
        } else {
            sb.append(" - ").append(String.format("%.6f", Math.abs(a[1]))).append("x");
        }
        sb.append("\n");
        return sb.toString();
    }

    /**
     * Calcula el coeficiente de correlación r para regresión lineal simple
     * @param puntos Arreglo bidimensional con las coordenadas (x, y)
     * @return Valor del coeficiente de correlación r
     */
    public static double coeficienteCorrelacion(double[][] puntos) {
        int n = puntos.length;
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0, sumY2 = 0;

        for (double[] p : puntos) {
            double x = p[0];
            double y = p[1];
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
            sumY2 += y * y;
        }

        double num = n * sumXY - sumX * sumY;
        double den = Math.sqrt((n * sumX2 - sumX * sumX) * (n * sumY2 - sumY * sumY));

        if (den == 0) return 0;
        return num / den;
    }
}