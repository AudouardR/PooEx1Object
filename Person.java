import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Person {
	// Liste statique pour stocker toutes les personnes
    private static final List<Person> people =
            Collections.synchronizedList(new ArrayList<>());
    // Liste statique des personnes nées en France ou qui résident à Paris
    private static final List<Person> peopleFilteredList =
            Collections.synchronizedList(new ArrayList<>());
	
	// Attributs
	String firstName;
	String lastName;
	int age;
	String address;
	City bornCity;
	
	// Constructeurs
	public Person(String lastName, String firstName, int age, String address, City bornCity) {
		setLastName(lastName);
		setFirstName(firstName);
		setAge(age);
		setAddress(address);
		setBornCity(bornCity);
		getPeople().add(this);
	}
	public Person(String lastName, String firstName, int age, String address) {
		setLastName(lastName);
		setFirstName(firstName);
		setAge(age);
		setAddress(address);
		getPeople().add(this);
	}
	public Person(String lastName, String firstName, int age) {
		setLastName(lastName);
		setFirstName(firstName);
		setAge(age);
		getPeople().add(this);
	}
	public Person(String lastName, String firstName) {
		setLastName(lastName);
		setFirstName(firstName);
		getPeople().add(this);
	}
	
	// Accesseurs

	public static List<Person> getPeople() {
		return people;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public City getBornCity() {
		return bornCity;
	}
	public void setBornCity(City bornCity) {
		this.bornCity = bornCity;
	}
	
	// Méthodes
	public String toString() {
		return "Person [lastName=" + getLastName() + 
				", firstName=" + getFirstName() +
				", age=" + getAge() +
				", address=" + (getAddress() == null ? "unknown" : getAddress()) + "]" +
				"Born" + getBornCity();
	}
	public void display() {
		System.out.println(getLastName() + ", " + 
							getFirstName() + ", " + 
							getAge() + " ans" + 
							(getAddress() == null ? "" : (", habitant " + getAddress())) + 
							(getBornCity() == null ? "" : (", Ville de naissance : " + 
							getBornCity().getName() + ", " + 
							getBornCity().getState() + 
							(getBornCity().getNbInhabitants() == 0 ? "" : ", " + getBornCity().getNbInhabitants() + " habitants"))
							));
	}
}
