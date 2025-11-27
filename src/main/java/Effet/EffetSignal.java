package Effet;
import bandeau.Bandeau;

import java.awt.Color;
import java.awt.Font;

public class EffetSignal implements effet {
    public void appliquer(bandeau.Bandeau bandeau) {
       for (int i = 0; i < 5; i++) {
       bandeau.setBackground(Color.YELLOW);
       bandeau.sleep(100);
       bandeau.setBackground(Color.BLUE);
       bandeau.sleep(100);
       bandeau.setBackground(Color.RED);
       bandeau.sleep(100);
       bandeau.setBackground(Color.GREEN);
       bandeau.sleep(100);
       }
        bandeau.sleep(1000);
    }
}
