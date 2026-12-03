package lab09;

public class Penguin extends Bird implements Swimmable {

	public Penguin(String name) {
		super(name);
	}

	@Override
	public void makeNest() {
		System.out.println(getName() + " builds a nest out of pebbles.");
	}
	@Override
	public void move() {
		System.out.println("Waddling like a Penguin!");
	}
	@Override
	public void swim() {
		System.out.println("Swimming like a Penguin!");
	}
}