package lab09;

enum AnimalType {

	 Fish,
	 Amphibian,
	 Reptil,
	 Mammal,
	 Bird,
	Invertebrate
}

public abstract class Animal implements Movable {
	
	AnimalType animalType;
	private String name;
	
	public Animal(AnimalType animalType, String name) {
		this.name = name;
		this.animalType = animalType;
	}

	public String getName() {
		return name;
	}
}
