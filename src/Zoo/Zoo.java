package Zoo;

import java.util.HashMap;

public class Zoo {
	HashMap<String, Integer> animalMap = new HashMap<>();
	
	String[ ] originalAnimals = {"Zebra", "Lion", "Buffalo"};
	String[ ] newAnimals = {"Zebra", "Gazelle", "Buffalo", "Zebra"};
	
	public Zoo() {
		addAnimals(originalAnimals);
		addAnimals(newAnimals);
		displayAnimalData();
	}

	void addAnimals(String[ ] animals) {
		for (String animal : animals) {	
			if (animalMap.containsKey(animal)) animalMap.put(animal, animalMap.get(animal) + 1);
			else animalMap.put(animal,  1);
		}
	}
	
	void displayAnimalData()  {
		for (String animal : animalMap.keySet()) {
			System.out.println(animal + "\t" + animalMap.get(animal));
		}
		
	}
	public static void main(String[] args) {
		new Zoo();
	}
}
