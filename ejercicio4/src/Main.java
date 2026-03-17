import com.tienda.descuentos. *;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        Scanner tommy = new Scanner(System.in);
        System.out.println("***Sistema de descuentos***");
        System.out.println("Ingrese el tipo de cliente: (Platino, Oro, Regular)");
        String tipo = tommy.nextLine().toUpperCase();



        Cliente cliente = switch (tipo)
        {
            case "PLATINO" -> new ClientePlatino();
            case "ORO"     -> new ClienteOro();
            default        -> new Cliente();
        };

        double resultado= cliente.obtenerDescuento();

        System.out.println("El descuento para el cliente " + tipo + " es: " + (resultado * 100) + "%");

        tommy.close();

        }

    }



