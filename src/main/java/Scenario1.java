

import java.util.ArrayList;
import java.util.List;
import bandeau.Bandeau;
import Effet.EffetColor;
import Effet.EffetLettre;
import Effet.EffetPolice;
import Effet.EffetRotationi;
import Effet.EffetSignal;
import Effet.EffetTaille;
import Effet.EffetZoom;
import Effet.effet;


public class Scenario1 {
    private List<ElementScenario1> elements;
    public bandeau.Bandeau bandeau;
        public static class ElementScenario1 {
            final effet effet;
            public int repetitions;
        public ElementScenario1(effet effet, int repetitions) {
            this.effet = effet;
            this.repetitions = repetitions;
            
        }}

        
        public void scenario1(bandeau.Bandeau Bandeau) {
        this.bandeau = Bandeau;
        this.elements = new ArrayList<ElementScenario1>();
            
        }
    public void ajouterEffet(effet effet, int repetitions) {
        ElementScenario1 element = new ElementScenario1(effet, repetitions);
        elements.add(element);
       
        }
    public void lancerScenario() {
        for (ElementScenario1 element : elements) {
            for (int i = 0; i < element.repetitions; i++) {
                element.effet.appliquer(bandeau);}
        

       
    }
}
}
