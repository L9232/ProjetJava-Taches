public class Tache {
    private final String titre;
    private boolean terminee;

    public Tache(String titre) {
        this.titre = titre;
        this.terminee = false;
    }

    public String getTitre() { return titre; }
    public boolean isTerminee() { return terminee; }
    public void marquerTerminee() { this.terminee = true; }

    @Override
    public String toString() {
        return (terminee ? "[X] " : "[ ] ") + titre;
    }
}
