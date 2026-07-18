package util;

import java.security.SecureRandom;
import java.sql.Timestamp;


public class CodigoUtil 
{

    public static final int DURACION_SEGUNDOS = 120;

    public static String generarCodigo() 
    {
        SecureRandom random = new SecureRandom();
        int numero = 100000 + random.nextInt(900000); // siempre 6 dígitos
        return String.valueOf(numero);
    }

    public static Timestamp calcularExpiracion()
    {
        long ahora = System.currentTimeMillis();
        return new Timestamp(ahora + (DURACION_SEGUNDOS * 1000L));
    }

    public static boolean esVigente(Timestamp expiracion)
    {
        if (expiracion == null) 
        {
            return false;
        }
        return expiracion.after(new Timestamp(System.currentTimeMillis()));
    }
}
