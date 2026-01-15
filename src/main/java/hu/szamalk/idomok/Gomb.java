package hu.szamalk.idomok;

public class Gomb extends FaIdom{
    private double sugar;

    public Gomb(double sugar){
        this.sugar = sugar;
    }

    @Override
    public double terfogat() {
        double a = (4 * Math.pow(sugar, 3) * Math.PI) / 3;
        return a;//(double) Math.round(a * 10) / 10;
    }

    @Override
    public String toString() {
        return "";
    }

    public double getSugar() {
        return sugar;
    }
}
