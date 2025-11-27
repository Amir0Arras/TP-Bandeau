package Effet;

public class EffetRotationi implements effet {
    public void appliquer(bandeau.Bandeau Bandeau) {
        Bandeau.setRotation(45.f);
        Bandeau.sleep(100);
        Bandeau.setRotation(0.f);
    }
}
