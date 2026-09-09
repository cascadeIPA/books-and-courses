package humans;

public class Villager extends Human {
	public Villager(String name) {
		super(name);
	}
	@Override
	public void display() {
		System.out.println(getName() + " is a clever villager trying to trap a duck");
	}
}
