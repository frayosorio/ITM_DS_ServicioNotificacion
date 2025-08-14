package servicios;

public class NotificacionSMS implements INotificacion {

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando mensaje SMS:[" + mensaje + "]");
    }

}
