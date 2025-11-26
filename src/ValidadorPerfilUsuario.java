import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void usuario() {
        Scanner scanner = new Scanner(System.in);

        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.println("Ingresa tu nombre: ");
        nombreUsuario = scanner.nextLine();

        System.out.println("Ingresa tu edad: ");
        edad = scanner.nextInt();

        scanner.nextLine();

        System.out.println("Ingresa tu saldo: ");
        saldoCuenta = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Eres premium (true o false) : ");
        esPremium = scanner.nextBoolean();

        scanner.nextLine();

        boolean accesoExclusivo = (edad >= 18) && esPremium;
        boolean calificaPromocion = (saldoCuenta > 1000) || (edad > 25);
        boolean perfilIncompleto = (saldoCuenta == 0) || (nombreUsuario.equals("invitado"));
        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);

        System.out.println("\n Pefil de "+ nombreUsuario);
        System.out.println("¿Tienes acceso exclusivo? "+ accesoExclusivo);
        System.out.println("¿Calificas para la promoción? "+ calificaPromocion);
        System.out.println("¿Tines el perfil incompleto? "+ perfilIncompleto);
        System.out.println("¿Tienes el perfil activo? "+ perfilActivoTotal);
    }
}
