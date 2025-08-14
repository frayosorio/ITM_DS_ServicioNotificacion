package servicios;

public class NotificacionWhatsapp implements INotificacion {

    @Override
    public void notificar(String mensaje) {
       System.out.println("Enviando mensaje WHATSAPP:[" + mensaje + "]");
    }

}
