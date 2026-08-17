
public class City {
	// Nombre d'instances de la classe
	private static int nbCities = 0;
	
	// Attributs
	private String name;
	private String state;
	private long nbInhabitants;
	
	// Constructeurs
	public City(String name, String state, long nbInhabitants) {
		setName(name);
		setState(state);
		setNbInhabitants(nbInhabitants);
		nbCities++;
	}
	public City(String name, String state) {
		setName(name);
		setState(state);
		setNbInhabitants(0);
		nbCities++;
	}
	public City(String name, long nbInhabitants) {
		setName(name);
		setState("unknown");
		setNbInhabitants(nbInhabitants);
		nbCities++;
	}
	public void finalize() {
		nbCities--;
	}
	
	// Accesseurs
	public static int getNbCities() {
        return nbCities;
    }
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public long getNbInhabitants() {
		return nbInhabitants;
	}
	public void setNbInhabitants(long nbInhabitants) {
		if (nbInhabitants < 0) {
			throw new RuntimeException("Le nombre d'habitants ne peut pas être négatif !");
		}
		this.nbInhabitants = nbInhabitants;
	}
	
	// Méthodes
	public String toString() {
		return "City [name=" + getName() + ", " + 
				"state=" + getState() + 
				", nbInhabitants=" + getNbInhabitants() + "]";
	}
	public void addOrRemoveInhabitants(long inhabitants) {
		this.nbInhabitants = ((this.nbInhabitants + inhabitants < 0) ? 0 : this.nbInhabitants + inhabitants);
	}
	public void display() {
		System.out.println("ville de " + getName() + 
							((getState() == "unknown") ? "" : (" " + ((getState().equals("Maroc") ? "au" : "en") + " " + getState()))) + 
							" ayant " + getNbInhabitants() + " habitants");
	}
	public static void displayNbCities() {
		System.out.println("Nombre de villes : " + getNbCities());
	}
}
