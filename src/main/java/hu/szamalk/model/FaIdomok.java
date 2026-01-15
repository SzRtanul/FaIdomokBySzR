package hu.szamalk.model;

import java.util.ArrayList;
import java.util.List;

public class FaIdomok {
    private List<FaIdom> idomok;

    public FaIdomok(){
        idomok = new ArrayList<>();
    }

    public double osszSuly(){
        double osszSuly = 0;
        for (FaIdom idom : idomok){
            osszSuly += idom.suly();
        }
        return osszSuly;
    }

    public double osszGombSuly(){
        double osszSuly = 0;
        for (FaIdom idom : idomok){
            if(idom instanceof Gomb) osszSuly += idom.suly();
        }
        return osszSuly;
    }

    public FaIdom minV(){
        double min = Integer.MAX_VALUE;
        double aktual = 0;
        FaIdom minIdom = null;
        for (FaIdom idom : idomok){
            aktual = idom.terfogat();
            if(aktual < min){
                min = aktual;
                minIdom = idom;
            }
        }
        return minIdom;
    }

    public FaIdom maxV(){
        double max = Integer.MIN_VALUE;
        double aktual = 0;
        FaIdom maxIdom = null;
        for (FaIdom idom : idomok){
            aktual = idom.terfogat();
            if(aktual > max){
                max = aktual;
                maxIdom = idom;
            }
        }
        return maxIdom;
    }

    public void run(){
        Media
    }
}
