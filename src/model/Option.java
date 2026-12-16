package model;

public class Option {
    final String name;
    private int cost;
    private int freq;
    public Option(String name, int cost, int freq) {
        this.name = name;
        this.freq = freq;
        this.cost = cost;
    }
    public String getName() {
        return name;
}
    public int getCost() {
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }
    public int getFreq() {
        return freq;
    }
}