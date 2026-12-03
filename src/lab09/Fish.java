package lab09;

public class Fish extends Animal implements Swimmable {

	public Fish(String name) {
		super(AnimalType.Fish, name);
	}
	
	public void swim() {
		System.out.println(getName() + " is swimming.");
	}
	@Override
	public void move() {
		System.out.println("Swimming like a fish!");
	}

}