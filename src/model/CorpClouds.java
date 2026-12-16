package model;

public class CorpClouds extends Clouds {
    public CorpClouds(String name, double basePrcie, int type){
        super(name, basePrcie,type);
    }

    @Override
    public double calculatePrice() {
        return getBasePrice()*getCoeff(type)*10;
    }
    @Override
    public double usePromo(double price, String code) {
        IO.println("компании не могут использовать промокоды");
        return price;
    }
}
