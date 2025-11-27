package Effet;

public class EffetColor implements effet {
    public void appliquer(bandeau.Bandeau Bandeau) {
        Bandeau.setForeground(java.awt.Color.RED);
        Bandeau.sleep(1000);
    }
}
