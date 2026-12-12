package ecole;

public abstract class Personne {
	private String nom;
	private String prenom;
	private String email;
	
public Personne(String nom,String prenom,String email) {
	this.nom=nom;
	this.prenom=prenom;
	this.email=email;}
public String getnom(){
	return nom;
}
public String getprenom() {
	return prenom;
	
}
public String getemail() {
	return email;
}
public abstract String getRole();


public void afficherInfos() {
	System.out.println("Role: "+ getRole());
	System.out.println("Nom :"+ nom);
	System.out.println("Prénom: "+ prenom);
	System.out.println("E-mail:" + email);
	}
}