package util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;


public class PasswordUtil 
{

    private static final int SALT_LENGTH = 16;

    public static String encriptar(String passwordPlano) 
    {
        try {
            byte[] salt = new byte[SALT_LENGTH];
            new SecureRandom().nextBytes(salt);
            byte[] hash = hashConSalt(passwordPlano, salt);
            return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) 
        {
            throw new RuntimeException("Error al encriptar la contraseña", e);
        }
    }

    public static boolean verificar(String passwordPlano, String passwordAlmacenada) {
        try {
            if (passwordAlmacenada == null) 
            {
                return false;
            }
            String[] partes = passwordAlmacenada.split(":");
            if (partes.length != 2) 
            {
                return false;
            }
            byte[] salt = Base64.getDecoder().decode(partes[0]);
            byte[] hashAlmacenado = Base64.getDecoder().decode(partes[1]);
            byte[] hashCalculado = hashConSalt(passwordPlano, salt);
            return MessageDigest.isEqual(hashAlmacenado, hashCalculado);
        } catch (Exception e) 
        {
            return false;
        }
    }

    private static byte[] hashConSalt(String password, byte[] salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        return md.digest(password.getBytes());
    }
}
