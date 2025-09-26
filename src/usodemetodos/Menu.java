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
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        // Objeto para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);
        
        // Objeto de la clase Metodos para poder INVocar sus métodos
        UsoDeMetodos miObjeto = new UsoDeMetodos(); 
        
        int opcion = 0;

        do {
            // Mostrar el menú de opciones
            System.out.println("\n--- Menú de Métodos ---");
            System.out.println("1. Saludo en Mayúsculas");
            System.out.println("2. Incrementar Número");
            System.out.println("3. Sumar (Dos parámetros) - OVERLOAD");
            System.out.println("4. Sumar (Tres parámetros) - OVERLOAD");            System.out.println("5. Comparar Números (Booleano)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            // Validar que la entrada sea un número
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir la línea pendiente
            } else {
                System.out.println(" Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Consumir la entrada no válida
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese un nombre: ");
                    String nombre = scanner.nextLine();
                    // INVOCACIÓN del método saludoMayus
                    String resultadoSaludo = miObjeto.saludoMayus(nombre);
                    System.out.println("Resultado del método: " + resultadoSaludo);
                    break;
                case 2:
                    System.out.print("Ingrese un número entero: ");
                    if (scanner.hasNextInt()) {
                        int num = scanner.nextInt();
                        scanner.nextLine();
                        // INVOCACIÓN del método incrementarNum
                        int resultadoIncremento = miObjeto.incrementarNum(num);
                        System.out.println("Resultado del método (incrementado): " + resultadoIncremento);
                    } else {
                        System.out.println(" Entrada no válida. Se esperaba un número.");
                        scanner.nextLine();
                    }
                    break;
                case 3:
                    System.out.print("Ingrese el primer número para sumar: ");
                    int numA = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    System.out.print("Ingrese el segundo número para sumar: ");
                    int numB = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    scanner.nextLine();
                    // INVOCACIÓN del método sumar con DOS parámetros
                    int resultadoSuma2 = miObjeto.sumar(numA, numB);
                    System.out.println("Resultado de la suma (2 parámetros): " + resultadoSuma2);
                    break;
                case 4:
                    System.out.print("Ingrese el primer número para sumar: ");
                    int numX = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    System.out.print("Ingrese el segundo número para sumar: ");
                    int numY = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    System.out.print("Ingrese el tercer número para sumar: ");
                    int numZ = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    scanner.nextLine();
                    // INVOCACIÓN del método sumar con TRES parámetros (demostrando OVERLOAD)
                    int resultadoSuma3 = miObjeto.sumar(numX, numY, numZ);
                    System.out.println("Resultado de la suma (3 parámetros): " + resultadoSuma3);
                    break;
                case 5:
                    System.out.print("Ingrese el primer número a comparar: ");
                    int comp1 = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    System.out.print("Ingrese el segundo número a comparar: ");
                    int comp2 = scanner.hasNextInt() ? scanner.nextInt() : 0;
                    scanner.nextLine();
                    // INVOCACIÓN del método compararNum
                    boolean sonIguales = miObjeto.compararNum(comp1, comp2);
                    
                    // Lógica para imprimir un letrero más específico que 'true' o 'false'
                    System.out.print("Resultado de la comparación: ");
                    if (sonIguales) {
                        System.out.println(" ¡ Los números son IGUALES !");
                    } else {
                        System.out.println(" ¡ Los números son DIFERENTES !.");
                    }
                    break;
                case 6:
                    System.out.println("Saliendo del programa. ¡ Regresa pronto ! ");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}