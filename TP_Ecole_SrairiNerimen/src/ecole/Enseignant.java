package ecole;

public class Enseignant extends Personne {
	public String specialiste;
	private int nbHeures;

	public Enseignant(String nom,String prenom,String email, String specialiste, int nbHeures) {
		super(nom,prenom,email);
		this.specialiste=specialiste;
		this.setNbHeures(nbHeures);
		
	}
	
	
	@Override
	public String getRole() {
		return "Enseignant";
	}
	


	public int getNbHeures() {
		return nbHeures;
	}


	public void setNbHeures(int nbHeures) {
		this.nbHeures = nbHeures;
	}
	@Override
    public void afficherInfos() {

        super.afficherInfos();
        System.out.println("Spécialité :"+ specialiste);
        System.out.println("Nombre d'heures :"+nbHeures);
	}
}
	
