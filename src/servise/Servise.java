package servise;

import billing.Billing;
import model.CorpClouds;
import model.UserClouds;
import servise.impl.EmailNotification;
import servise.impl.SmsNotification;
import servise.impl.ContactPr;

import java.util.Scanner;
public class Servise {
    public static void main(){
        Billing smsb=new Billing(new SmsNotification());
        Billing emailb=new Billing(new EmailNotification());
        System.out.println("Введите объём: 100 / 512 / 2048 ГБ");
        Scanner sc = new Scanner(System.in);
        int gb = sc.nextInt();
        UserClouds chel = new UserClouds("qqq", 1000, gb, 3);
        double chelPrice = chel.calculatePrice();
        double chelPricePromo = chel.usePromo(chelPrice, "student13");
        System.out.println("Тариф: " + gb + " ГБ, частота: " + chel.getFreq());
        System.out.println("Цена без промокода: " + chelPrice);
        System.out.println("Цена с PROMO10: " + chelPricePromo);
        String phone = "+79990295603";
        if (ContactPr.valPhone(phone)) {
            smsb.process(chel, phone, chelPricePromo);
        } else {
            System.out.println("Некорректный телефон: " + phone);
        }
        int gbcorp = 2048;
        CorpClouds corpSub = new CorpClouds("qqq corporative", 1000, gbcorp);
        double corpPrice = corpSub.calculatePrice();
        System.out.println("Тариф: " + gbcorp + " ГБ");
        System.out.println("Цена: " + corpPrice);
        String email = "corpmail@gmail.com";
        if (ContactPr.valEmail(email)) {
            emailb.process(corpSub, email, corpPrice);
        } else {
            System.out.println("Некорректный email: " + email);
        }
        System.out.println("Глобальная статистика:");
        Billing.printGlobalStas();
    }
}
