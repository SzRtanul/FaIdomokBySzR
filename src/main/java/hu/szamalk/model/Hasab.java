package hu.szamalk.model;

public class Hasab extends FaIdom{
    double a, b, magassag;

    public Hasab(double a, double b, double magassag){
        this.a = a;
        this.b = b;
        this.magassag = magassag;
    }

    @Override
    public double terfogat() {
        return a * b * magassag;
    }

    public String toString(){
        return "";
    }
}
