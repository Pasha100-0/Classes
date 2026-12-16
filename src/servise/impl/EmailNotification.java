package servise.impl;

public class EmailNotification implements NotificationServise {
    @Override
    public void SendNotification(String message, String recip) {
        IO.println("На адрес "+recip+" отправлено письмо "+ message);
    }
}
