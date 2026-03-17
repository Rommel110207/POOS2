import java.util.Scanner;

//Sistema de contraseñas: si tiene <8 catalogarla como insegura, Si tiene >= 8 caracteres y al menos un número: “Moderada”, Si tiene >= 8, un número y una mayúscula: “Fuerte”

public class Contraseña

{
    Scanner tommy = new Scanner(System.in);
    private void validarContraseña()
    {
        System.out.println("Ingrese su contraseña: ");
        String password = tommy.nextLine();

        if (password.length() < 8)
        {
            System.out.println("Contraseña insegura");
        }
        else if (password.matches(".*\\d.*") && password.matches(".*[A-Z].*"))
        {
            System.out.println("Contraseña fuerte");
        }
        else if (password.matches(".*\\d.*"))
        {
            System.out.println("Contraseña moderada");
        }
        else
        {
            System.out.println("Contraseña insegura");
        }
    }
    public static void main(String[] args)
    {
        Contraseña contra = new Contraseña();
        contra.validarContraseña();



    }
}
