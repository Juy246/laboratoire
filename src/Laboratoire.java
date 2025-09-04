public class Laboratoire {
   public static void main(String[] args) {
        
        Souris s1 = new Souris(2, 50, "blanche", 2);
        Souris s2 = new Souris(0, 45, "grise");
        Souris s3 = new Souris(s2); // clone de s2
        
        // affichage des souris
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        
        s1.vieillir(); //age = 3
        s1.vieillir(); //age = 4
        //s1 vieillit de 2 mois
        System.out.println(s1); //affichage de s1
        
        s1.evolue(); //s1 vieillit jusqu'à la fin de sa vie
        s2.evolue(); //s2 vieillit jusqu'à la fin de sa vie
        s3.evolue(); //s3 clonée, vieillit jusqu'à la fin de sa vie

        
        System.out.println(s1); //affichage de s1
        System.out.println(s2); //affichage de s2
        System.out.println(s3); //affichage de s3, couleur doit être verte
                
    }
}
