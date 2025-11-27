import bandeau.Bandeau;

import java.awt.Color;
import java.awt.Font;
import Effet.*;
public class main {
    public static void main(String[] args) {
        Bandeau bandeau = new Bandeau();
        effet[] effets = {
            new EffetColor(),
            new EffetTaille(),
            new EffetPolice(),
            new EffetZoom(),
            new EffetLettre(),
            new EffetSignal()
        };

        String message = "Bienvenue au TP Bandeau !";

        for (effet effet : effets) {
            bandeau.setMessage(message);
            effet.appliquer(bandeau);
        }

        bandeau.close();
        Scenario1 scenario = new Scenario1();
        scenario.scenario1(bandeau);
        scenario.ajouterEffet(new EffetColor(),21);
        scenario.ajouterEffet(new EffetTaille(), 3);
        scenario.ajouterEffet(new EffetPolice(), 2);
        scenario.ajouterEffet(new EffetZoom(), 6);
        scenario.ajouterEffet(new EffetLettre(), 5);
        scenario.ajouterEffet(new EffetSignal(), 1);
        scenario.lancerScenario();
    }
    
}
