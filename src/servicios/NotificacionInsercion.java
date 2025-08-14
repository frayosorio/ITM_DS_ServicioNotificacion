package servicios;

public class NotificacionInsercion implements INotificacion {

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando mensaje de INSERCIÓN :[" + mensaje + "]");
    }

}
