package Open_Closed_System.Example1_problametic;

public enum NotificationType {
    SMS,
    WHATSAPP,
    EMAIL;

    public void  pushNotificationSMS(){
        System.out.println("sms is sended");
    }
    public void  pushNotificationWHATSAPP(){
        System.out.println("whatsapp is sended");
    }
    public void  pushNotificationEMAIL(){
        System.out.println("email is sended");
    }
}
