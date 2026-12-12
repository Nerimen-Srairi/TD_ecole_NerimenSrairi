package ecole;

public class Cours {
	private String intitule;
	private Enseignant enseignantResponsable ;
	private Etudiant[] etudiantsInscrits;
	private int nbEtudiants;
	
	public Cours(String intitule, Enseignant enseignantResponsable) {
        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;

        this.etudiantsInscrits = new Etudiant[10];
        this.nbEtudiants = 0;
    }
	public String getintitule() {
		return intitule;
	}
	public  Enseignant getenseignantResponsable() {
		return enseignantResponsable ;
	}
	
	public void ajouterEtudiant(Etudiant etudiant) {
        if (nbEtudiants < etudiantsInscrits.length) {
            etudiantsInscrits[nbEtudiants] = etudiant;
            nbEtudiants++;
        } else {
            System.out.println("La liste est pleine. ");
        }
	}
	

	public void afficherMeilleurEtudiant() {

	    if (nbEtudiants == 0) {
	        System.out.println("Aucun étudiant inscrit.");
	        return;
	    }

	    Etudiant meilleur = etudiantsInscrits[0];

	    for (int i = 1; i < nbEtudiants; i++) {

	        if (etudiantsInscrits[i].calculerMoyenne()
	                > meilleur.calculerMoyenne()) {

	            meilleur = etudiantsInscrits[i];
	        }
	    }

	    System.out.println("Meilleur étudiant: "
	            + meilleur.getnom() + " " + meilleur.getprenom());

	    System.out.println("Moyenne : " + meilleur.calculerMoyenne());
	}


	

}
