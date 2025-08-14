package servicios;

public class NotificacionEmail implements INotificacion{

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando mensaje por EMAIL :[" + mensaje + "]");
    }

}
