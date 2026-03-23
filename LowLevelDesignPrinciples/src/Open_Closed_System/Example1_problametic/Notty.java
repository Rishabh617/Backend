package Open_Closed_System.Example1_problametic;
import java.util.*;
public class Notty {
    public void send_notification(List<NotificationType> notiList){
        for(NotificationType value : notiList){
            if(value == NotificationType.EMAIL){
                value.pushNotificationEMAIL();
            }
            else if(value == NotificationType.SMS){
                value.pushNotificationSMS();

            }
            else if(value == NotificationType.WHATSAPP){
                value.pushNotificationWHATSAPP();

            }
        }
    }

    public static void main(String[] args) {
        Notty notty = new Notty();

        List<NotificationType> list = Arrays.asList(
                NotificationType.SMS,
                NotificationType.EMAIL
        );

        notty.send_notification(list);
    }
}
