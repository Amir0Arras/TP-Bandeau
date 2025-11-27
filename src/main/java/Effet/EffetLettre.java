package Effet;

public class EffetLettre implements effet {
    public void appliquer(bandeau.Bandeau Bandeau) {
        String s=Bandeau.getMessage();
        Bandeau.setMessage("");
        for (int i = 0; i <= s.length(); i++) {
            Bandeau.setMessage(s.substring(0, i));
            Bandeau.sleep(500);
        }
        Bandeau.setMessage("");
        for (int i = 0; i <= s.length(); i++) {
            Bandeau.setMessage(s.substring(s.length()-i));
            Bandeau.sleep(500);
        }
    }
}
