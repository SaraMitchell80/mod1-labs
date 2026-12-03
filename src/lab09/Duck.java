package lab09;

public class Duck extends Bird {

	public Duck(String name) {
		super(name);
	}

	@Override
	public void makeNest() {
		System.out.println(getName() + " builds a nest out of reeds near the water.");
	}
}