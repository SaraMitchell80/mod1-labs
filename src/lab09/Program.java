package lab09;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		ArrayList<Animal> animals = new ArrayList<>();
		
		animals.add(new Duck("Donald"));
		animals.add(new Penguin("Pingu"));
		animals.add(new Fish("Nemo"));
		for (Animal a : animals) {
			System.out.println(a.getName() + " - " + a.getClass().getSimpleName() + " (" + a.animalType + ")");
			a.move();

			if (a instanceof Bird) {
				((Bird) a).makeNest();
			}

			if (a instanceof Flyable) {
				((Flyable) a).fly();
			}

			if (a instanceof Swimmable) {
				((Swimmable) a).swim();
			}
		}
	}
}


