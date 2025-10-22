package repository;

import entity.Logement;

import java.util.ArrayList;
import java.util.List;

import static entity.Type.Studio;

public class LogementRepository {
    List<Logement> logements;
    public LogementRepository(){
        logements = new ArrayList<>();

        Logement l1 = new Logement(1,"Rue bourguiba","El ghazela","Ariana",Studio,"uuuuu",457);
        Logement l2 = new Logement(2,"Rue Hached","Ariana","Ariana",Studio,"aaaaaa",555);
        Logement l3 = new Logement(3,"Rue bourguiba","Sousse","Ariana",Studio,"ssssss",384);

        logements.add(l1);
        logements.add(l2);
        logements.add(l3);
    }
    public List<Logement> getAllLogements(){
        return logements;
    }
}