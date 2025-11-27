package Effet;

public class EffetPolice implements effet {
    public void appliquer(bandeau.Bandeau Bandeau) {
        Bandeau.setFont(new java.awt.Font("Serif", java.awt.Font.BOLD, 24));
        Bandeau.sleep(1000);
    }
}
