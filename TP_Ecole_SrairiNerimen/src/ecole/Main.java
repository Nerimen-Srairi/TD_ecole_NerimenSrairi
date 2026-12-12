package ecole;

public class Main {

	public static void main(String[] args) {
		Etudiant e1= new Etudiant (
				"Tounsi ","Mohamed","Mohamed@gmail","E001");
		
		Etudiant e2= new Etudiant (
		
				"Ben said", "Majdi","Majdi@gmail.com","E002");
		e1.ajouterNote(15.0);
		e1.ajouterNote(17.0);
		
		e2.ajouterNote(18.5);
		e2.ajouterNote(16.0);
		
		Enseignant ens1=new Enseignant(
				"Rahmouni","Youssef","Youssef@gmail","Informatique",8);
		
		Enseignant ens2=new Enseignant(
				"Mourou","Aziz","Aziz@gmail","Mathématiques",11);
		 Personne[] personnes = {e1, e2, ens1, ens2};
		 
		 for (Personne p : personnes) {
	            p.afficherInfos();
	            System.out.println("------------------");}
		
	
	
	Cours cours = new Cours("Programmation Java", ens1);

	cours.ajouterEtudiant(e1);
	cours.ajouterEtudiant(e2);

	cours.afficherMeilleurEtudiant();
	}
}
//Question 11:
//Même si tous les objets sont déclarés comme Personne, Java reconnaît leur vrai type :Étudiant ou Enseignant,
//Il exécute donc la méthode correspondante à chaque objet. 
//C'est ce qu'on appelle le polymorphisme.
