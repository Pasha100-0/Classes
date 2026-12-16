package billing;
import model.Clouds;
import servise.impl.NotificationServise;
public class Billing {
    private final NotificationServise notificationServise;
    private static int kCount;
    private static double totalCost;
    public Billing(NotificationServise notificationServise){
        this.notificationServise=notificationServise;
    }
    public void process(Clouds clouds, String contact, double price){
        kCount++;
        totalCost+=price;
        String message = "оплачена подписка на "+clouds.getName()+"на " + clouds.getType() + " ГБ. Сумма: " + price;
        notificationServise.SendNotification(message, contact);}
    public static void printGlobalStas(){
        IO.println("кол-во оплат: "+kCount);
        IO.println("общаяя стоимость: "+totalCost);
    }
}
