package util;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

 public class EmailUtil 
{

    private static final String USUARIO_SMTP = "tadeogabriel287@gmail.com";
    private static final String PASSWORD_SMTP = "ainn gonl acjn pfqi";

    public static void enviarCorreoVerificacion(String destinatario, String codigo) 
    {

        String asunto = "Tu código de verificación";

        String cuerpo = "Hola.\n\n"
                + "Tu código de verificación es:\n\n"
                + codigo
                + "\n\nIngresa este código en la página de verificación para activar tu cuenta.\n\n"
                + "Si no realizaste este registro, ignora este mensaje.";

        enviarCorreo(destinatario, asunto, cuerpo);
    }

    private static void enviarCorreo(String destinatario,
                                     String asunto,
                                     String cuerpo) 
    {

        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() 
        {

            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(
                        USUARIO_SMTP,
                        PASSWORD_SMTP
                );
            }
        });

        try {

            Message mensaje = new MimeMessage(session);

            mensaje.setFrom(new InternetAddress(USUARIO_SMTP));

            mensaje.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(destinatario)
            );

            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo);

            Transport.send(mensaje);

            System.out.println("Correo enviado correctamente a: "
                    + destinatario);

        } catch (MessagingException e) {

            System.out.println("Error al enviar el correo:");
            e.printStackTrace();
        }
    }
}