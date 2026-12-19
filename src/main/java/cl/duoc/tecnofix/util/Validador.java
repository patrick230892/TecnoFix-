package cl.duoc.tecnofix.util;

public class Validador {

    public static boolean noVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public static boolean esRutValido(String rut) {
        return noVacio(rut) && rut.trim().matches("^[0-9.]+-[0-9kK]$");
    }

    public static boolean esCorreoValido(String correo) {
        return noVacio(correo) && correo.contains("@") && correo.contains(".");
    }

    public static boolean esCostoValido(int costo) {
        return costo >= 0;
    }
}

