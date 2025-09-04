
public class Souris {

    private int age;
    private int poids;
    private String couleur;
    private int esperanceVie;
    private boolean clonee;

    public static int age_DEFAULT = 0;
    public static final int ESPERANCE_VIE_DEFAULT = 36;

    public Souris(int age, int poids, String couleur) {
        this.age = age;
        this.poids = poids;
        this.couleur = couleur;
        this.clonee = false;
        this.esperanceVie = ESPERANCE_VIE_DEFAULT;
        System.out.println("Une nouvelle souris!");
    }

    public Souris(int age, int poids, String couleur, int esperanceVie) {
        this.age = age;
        this.poids = poids;
        this.couleur = couleur;
        this.esperanceVie = esperanceVie;
        this.clonee = false;
        System.out.println("Une nouvelle souris!");
    }

    public Souris(Souris souris) {
        this.age = 0;
        this.poids = souris.poids;
        this.couleur = souris.couleur;
        this.esperanceVie = (int) (souris.esperanceVie * 0.8);
        this.clonee = true;
        System.out.println("Clone d'une souris!");
    }

    public String toString() {
        String message = "Une souris " + this.couleur;
        if (this.clonee) {
            message += ", clonée,";
        }
        return message + " de " + this.age + " mois et pesant " + this.poids + " grammes.";
    }

    public int vieillir() {
        this.age++;
        
        if (clonee && age > esperanceVie / 2) {
            couleur = "verte";
        }

        return age;
    }

    public void evolue() {
        while (this.age < esperanceVie) {
            vieillir();
        }
    }
}
