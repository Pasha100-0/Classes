package servise.impl;

public class SmsNotification implements NotificationServise {
    @Override
    public void SendNotification(String message, String recip) {
        IO.println("На номер "+recip+" отправлено письмо "+ message);
    }
}
