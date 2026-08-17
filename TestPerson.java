
public class TestPerson {

	public static void main(String[] args) {
		
		Person manu = new Person("Macron", "Emmanuel", 48, "Elysée à Paris", new City("Amiens","France"));
		Person sarko = new Person("Sarkozy", "Nicolas", 71, "Neuilly-sur-Seine", new City("Paris","France", 2000000));
		Person starmer = new Person("Starmer", "Keir", 63, "10 Downing Street à Londres", new City("Londres","Royaume-Uni"));
		Person depardieu = new Person("Depardieu", "Gérard", 72, "Moscou", new City("Châteauroux", "France"));
		Person kravitz = new Person("Kravitz", "Lenny", 62, "Hôtel particulier à Paris", new City("New-York", "USA"));
		Person poutine = new Person("Poutine", "Vladimir", 73);
		Person trump = new Person("Trump", "Donald");
		
		for(Person person: Person.getPeople()) {
			System.out.println(person + "\n");
		}
		
		System.out.println("Liste des personnalités");
		for(Person person: Person.getPeople()) {
			person.display();
		}
		System.out.println("-------------------------");
		
		boolean filtered;
		
		System.out.println("Liste après notre filtre");
		for(Person person: Person.getPeople()) {
			filtered = true;
			if (person.getAddress() != null) {
				if (person.getAddress().contains("Paris")) filtered = false;
			}
			if (person.getBornCity() != null) {
				if (person.getBornCity().getState() != null) {
					if (person.getBornCity().getState().equals("France")) filtered = false;
				}
			}
			if (!filtered) person.display();
		}
	}

}
