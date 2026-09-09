public class MyFirstApp {
	public static void main (String[] args) {
		System.out.println("I rule!");
		System.out.println("the World");
		
		int x = 3;
		String name = "Dirk max.";
		x = x * 17;
		System.out.println("X is " + x);
		double d = Math.random();
		
		//this is a comment
		while (x > 12) {
			x = x -1;

		}
		for (x = 0; x < 10; x = x + 1) {
			System.out.println("x is now " + x);
		}

		if (x == 10) {
			System.out.println("x nust be 10");
		} else {
			System.out.println("x isn't 10");
		}

		if ((x < 3) & (name.equals("Dirk max."))) {
			System.out.println("Gently");
		}

		System.out.print("This line runs no matter what");
	}
}
