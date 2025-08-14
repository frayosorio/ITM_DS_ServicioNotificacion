import servicios.Canal;
import servicios.INotificacion;
import servicios.NotificacionFactory;

public class App {
    public static void main(String[] args) throws Exception {
        
        NotificacionFactory nf=new NotificacionFactory();

        INotificacion notificacion=nf.crearNotificacion(Canal.WHATSAPP);

        notificacion.notificar("Hola muchachos del ITM");
    }
}
