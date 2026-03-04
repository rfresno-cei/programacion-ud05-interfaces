public class Regexps {
    public static void main(String[] args) {
        System.out.println(validarDNI("19301928A"));
    }

    public static boolean validarMatricula(String matricula) {
        boolean cumple = matricula.matches("[0-9]{4}[A-Z]{3}");
        return cumple;
    }

    public static boolean validarCodigoPostal(String cp) {
        return cp.matches("\\d{5}");
    }

    public static boolean validarEmail(String email) {
        return email.matches(".+@.+\\.[a-z]+");
    }

    public static boolean validarFecha(String fecha) {
        return fecha.matches("[0-9]{2}-[0-1][0-9]-[0-9]{4}");
    }

    public static boolean validarDNI(String dni) {
        return dni.matches("[0-9]{8}[A-Z]");
    }
}
