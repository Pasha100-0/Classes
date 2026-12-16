package model;

public abstract class Clouds{
    protected final String name;
    protected final double basePrice;
    protected final int type;
    protected final int frequency;
    public Clouds(String name, double basePrice, int type, int frequency){
        this.name=name;
        this.basePrice=basePrice;
        this.type=type;
        this.frequency=frequency;
    }
    public Clouds(String name, double basePrice, int type){
        this(name,basePrice, type,1);
    }
    public static int getCoeff(int type){
        int coeff=type;
        return switch (coeff){
            case 100 -> 1;
            case 512 -> 2;
            case 2048-> 4;
            default -> 1;
        };
    }
    public abstract double calculatePrice();
    public double usePromo(double price, String code){
        if ("student13".equalsIgnoreCase(code)){
            return price*0.5;
        }
        else{return price;}
    }
    public String getName(){ return name;}
    public double getBasePrice(){ return basePrice;}
    public int getType(){ return type;}
    public int getFreq(){ return frequency;}
}