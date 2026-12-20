package util;

/** Funciones de validación reutilizables. */
public final class Validaciones {
    private Validaciones() { }

    /** Normaliza el RUT y comprueba su dígito verificador mediante módulo 11. */
    public static String rut(String valor) {
        String limpio = texto(valor, "RUT").replace(".", "").replace("-", "").toUpperCase(java.util.Locale.ROOT);
        if (!limpio.matches("[0-9]{7,8}[0-9K]")) throw new exception.DatoInvalidoException("Formato de RUT inválido");
        String cuerpo = limpio.substring(0, limpio.length()-1);
        int suma = 0, factor = 2;
        for (int i = cuerpo.length()-1; i >= 0; i--) {
            suma += (cuerpo.charAt(i)-'0') * factor;
            factor = factor == 7 ? 2 : factor+1;
        }
        int resto = 11-suma%11;
        String dv = resto == 11 ? "0" : resto == 10 ? "K" : String.valueOf(resto);
        if (!limpio.endsWith(dv)) throw new exception.DatoInvalidoException("Dígito verificador del RUT inválido");
        return cuerpo + "-" + dv;
    }

    public static String texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new exception.DatoInvalidoException("El campo " + campo + " no puede estar vacío");
        }
        return valor.trim();
    }
}
