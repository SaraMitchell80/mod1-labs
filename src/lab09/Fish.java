package lab09;

public class Fish extends Animal {

	public Fish(String name) {
		super(AnimalType.Fish, name);
	}
	
	public void swim() {
		System.out.println(getName() + " is swimming.");
	}
}