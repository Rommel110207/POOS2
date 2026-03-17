import java.util.Scanner;

public class Main
{

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        System.out.println("Ingrese el día:");
        int dia = sc.nextInt();
        System.out.println("Ingrese el mes:");
        int mes = sc.nextInt();
        System.out.println("Ingrese el año:");
        int año = sc.nextInt();

        if (esFechaValida(dia, mes, año)) {
            System.out.println("La fecha es válida.");
            //Para año Bisiesto
            if (mes == 2 && dia == 29) {
                if (esBisiesto(año)) {
                    System.out.println("El año es bisiesto, por lo que el 29 de febrero es válido.");
                } else {
                    System.out.println("El año no es bisiesto, por lo que el 29 de febrero no es válido.");
                }
            }
        } else {
            System.out.println("La fecha no es válida.");
        }


    }

    private static boolean esFechaValida(int dia, int mes, int año)
    {
        if (año < 1 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }

        int diasEnMes;

        switch (mes) {
            case 2:
                diasEnMes = esBisiesto(año) ? 29 : 28;
                break;
            case 4: case 6: case 9: case 11:
                diasEnMes = 30;
                break;
            default:
                diasEnMes = 31;
        }

        return dia <= diasEnMes;
    }

    private static boolean esBisiesto(int año)
    {
        // Un año es bisiesto si es divisible por 4 pero no por 100, o si es divisible por 400.
        return (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);
    }
}
