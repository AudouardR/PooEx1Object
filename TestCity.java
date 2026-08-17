
public class TestCity {
	public static void main(String[] args) {
		// Ville avec pays et nombre d'habitants
		City toulouse = new City("Toulouse", "France", 450000);
		System.out.println(toulouse + "\n");
		
		// Ville sans nombre d'habitants (= 0 par défaut)
		City rabat = new City("Rabat", "Maroc");
		System.out.println(rabat + "\n");
		
		// Ville sans pays (= unknown par défaut)
		City bordeaux = new City("Bordeaux", 600000);
		System.out.println(bordeaux + "\n");
		
		// Ajouter et retirer des habitants
		rabat.addOrRemoveInhabitants(20000);
		System.out.println(rabat + "\n");
		rabat.addOrRemoveInhabitants(-3000);
		System.out.println(rabat + "\n");
		bordeaux.addOrRemoveInhabitants(-700000);
		System.out.println(bordeaux + "\n");
		
		// Afficher les informations sur les villes au propre
		toulouse.display();
		rabat.display();
		bordeaux.display();
		
		// Afficher le nombre de villes
		City.displayNbCities();
	}
}
