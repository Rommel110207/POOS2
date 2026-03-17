//Crear el Scanner
import java.util.Scanner;



public class Switch {


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número del 1 al 7: ");
        int dia = sc.nextInt();

        String nombreDia = switch (dia)
        {
            case 1 -> "Lunes";
            case 2 -> "Martes";
            case 3 -> "Miércoles";
            case 4 -> "Jueves";
            case 5 -> "Viernes";
            case 6 -> "Sábado";
            case 7 -> "Domingo";
            default -> "Número inválido";
        };

        System.out.println("El día correspondiente es: " + nombreDia);
    }
}



