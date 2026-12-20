import java.util.ArrayList;
import java.util.List;

public class GestionnaireTaches {
    private final List<Tache> taches = new ArrayList<>();

    public void ajouter(String titre) { taches.add(new Tache(titre)); }
    public List<Tache> lister() { return taches; }

    public boolean marquerTerminee(int index) {
        if (index < 0 || index >= taches.size()) return false;
        taches.get(index).marquerTerminee();
        return true;
    }
}
