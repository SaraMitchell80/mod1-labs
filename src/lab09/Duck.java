package lab09;

public class Duck extends Bird implements Flyable, Swimmable {

	public Duck(String name) {
		super(name);
	}

	@Override
	public void makeNest() {
		System.out.println(getName() + " builds a nest out of reeds near the water.");
	}
	@Override
	public void move() {
		System.out.println("Moving like a Duck!");
	}

	@Override
	public void fly() {
		System.out.println("Flying like a Duck!");
	}

	@Override
	public void swim() {
		System.out.println("Swimming like a Duck!");
	}
}