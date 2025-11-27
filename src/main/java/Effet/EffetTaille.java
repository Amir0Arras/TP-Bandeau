package Effet;

public class EffetTaille implements effet {
    public void appliquer(bandeau.Bandeau Bandeau) {
        Bandeau.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 50));
        Bandeau.sleep(1000);
    }
}
