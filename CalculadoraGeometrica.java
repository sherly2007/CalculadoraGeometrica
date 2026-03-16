/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author USER
 */
public class CalculadoraGeometrica {

    /**
     * Calcula el área de un rectángulo.
     *
     * @param largo  La longitud del rectángulo.
     * @param ancho  El ancho del rectángulo.
     * @return El área calculada del rectángulo.
     */
    public static double calcularAreaRectangulo(double largo, double ancho) {
        // Paso 3: Realizar el cálculo
        double area = largo * ancho;
        // Paso 4: Retornar el resultado
        return area;
    }

    public static void main(String[] args) {
        // Definir las dimensiones del rectángulo
        double longitudRectangulo = 15.5; // Ejemplo de largo
        double anchoRectangulo = 8.0;    // Ejemplo de ancho

        // Paso 5: Llamar al método y mostrar el resultado en consola
        double resultadoArea = calcularAreaRectangulo(longitudRectangulo, anchoRectangulo);

        System.out.println("--- Cálculo del Área de un Rectángulo ---");
        System.out.println("Largo del rectángulo: " + longitudRectangulo);
        System.out.println("Ancho del rectángulo: " + anchoRectangulo);
        System.out.println("El área del rectángulo es: " + resultadoArea);
    }
}

    

