/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package usodemetodos;

/**
 *
 * @author Manuel Soto (Stll)
 */
public class UsoDeMetodos {

    /**
     *  Convierte un nombre a mayúsculas y concatena un saludo.
     * @param nombre El nombre a saludar.
     * @return El saludo en mayúsculas concatenado con " HOLA!".
     */
    public String saludoMayus(String nombre) { // Declaración del método
        // Convertir el nombre a mayúsculas
        String nombreMayusculas = nombre.toUpperCase();
        
        // Retornar el saludo
        return "¡" + nombreMayusculas + "!" + "¨¡ H O L A !";
    }

    /**
     * Incrementa un número entero en 1.
     * @param numero El número a incrementar.
     * @return El número incrementado en 1.
     */
    public int incrementarNum(int numero) { // Declaración del método
        return numero + 1;
    }

    /**
     *  Suma dos números enteros. (Sobrecarga 1 de sumar)
     * @param a Primer número.
     * @param b Segundo número.
     * @return La suma de a y b.
     */
    public int sumar(int a, int b) { // Declaración del método sobrecargado
        return a + b;
    }

    /**
     * Suma tres números enteros. (Sobrecarga 2 de sumar)
     * Este es un ejemplo de OVERLOAD (sobrecarga) de métodos,
     * ya que tiene el mismo nombre que el anterior pero diferente número de parámetros.
     * @param a Primer número.
     * @param b Segundo número.
     * @param c Tercer número.
     * @return La suma de a, b y c.
     */
    public int sumar(int a, int b, int c) { // Declaración del método sobrecargado
        return a + b + c;
    }

    /**
     * Compara si dos números enteros son iguales.
     * @param num1 Primer número a comparar.
     * @param num2 Segundo número a comparar.
     * @return true si los números son iguales, false en caso contrario.
     */
    public boolean compararNum(int num1, int num2) { // Declaración del método
        return num1 == num2;
    }
}

