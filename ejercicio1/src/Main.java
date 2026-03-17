//Un sistema de logística debe decidir el método de envío.
//Regla A: Si el peso es > 50kg y la distancia > 100km, usar “Transporte pesado”.
// Regla B: Si el peso es < 50kg pero el producto es “Frágil”, usar “Envío Premium”.
// Regla C: Si el peso es < 10kg y la distancia < 20km, usar “Dron”.

import java.util.Scanner;

public class Main
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args)
    {
        double peso;
        double distancia;
        String estado;

        System.out.println("Ingrese el peso del producto en kg:");
        peso = sc.nextDouble();
        System.out.println("Ingrese la distancia en km:");
        distancia = sc.nextDouble();
        System.out.println("¿El producto es frágil? (Y/N):");
        estado = sc.next();
        if (peso > 50 && distancia > 100) {
            System.out.println("Usar Transporte pesado");
        } else if ((peso < 50) && estado.equalsIgnoreCase("Y") && (distancia < 100)) {
            System.out.println("Usar Envío Premium");

        } else if (peso < 10 && distancia < 20) {
            System.out.println("Usar Dron");
        } else {
            System.out.println("No se cumple ninguna regla específica, se debe evaluar caso por caso.");
        }

        System.out.println("¿Desea ingresar otro producto? (Y/N):");
        String respuesta = sc.next();
        if (respuesta.equalsIgnoreCase("Y")) {
            main(args); // Llamar al método main para reiniciar el proceso

        } else {
            System.out.println("Gracias por usar el sistema de logística.");
        }
    }





}
