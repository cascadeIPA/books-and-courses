package humans;

public class Hunter extends Human {
	public Hunter(String name) {
		super(name);
	}
	
	@Override
	public void display() {
		System.out.println(getName() + " is a brave duck hunter!");
	}

}
