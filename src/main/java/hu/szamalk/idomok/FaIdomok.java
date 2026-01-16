package hu.szamalk.idomok;

import javafx.embed.swing.JFXPanel;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Platform;

public class FaIdomok {
    private List<FaIdom> idomok;
    MediaPlayer mediaPlayer;

    public FaIdomok(){
        idomok = new ArrayList<>();
        new JFXPanel();
        URL resource = FaIdomok.class.getResource("/Run.mp3");
        Media media = new Media(resource.toExternalForm());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setOnEndOfMedia(() -> {
            Platform.exit();
        });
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
        mediaPlayer.stop();
        mediaPlayer.play();
    }

    public List<FaIdom> getLista() {
        List<FaIdom> newStrs = new ArrayList<>(idomok);
        return newStrs;
    }

    public void ujIdom(FaIdom fi){
        idomok.add(fi);
    }
}
