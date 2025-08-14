package servicios;


public class NotificacionFactory {

    public INotificacion crearNotificacion(Canal canal) {
        switch (canal) {
            case INSERCION:
                return new NotificacionInsercion();
            case SMS:
                return new NotificacionSMS();
            case EMAIL:
                return new NotificacionEmail();
            case WHATSAPP:
                return new NotificacionWhatsapp();
            default:
                throw new IllegalArgumentException("Canal " + canal + " desconocido");
        }
    }
}
