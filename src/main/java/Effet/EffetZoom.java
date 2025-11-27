package Effet;


import bandeau.Bandeau;

import java.awt.Color;
import java.awt.Font;
public class EffetZoom implements effet {
    public void appliquer(bandeau.Bandeau Bandeau) {
        
        for (int i = 5; i < 60; i += 5) {
            Bandeau.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 5 + i));
            Bandeau.sleep(100);
        }
    }
}
