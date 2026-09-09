class DogV2 {
	int size;
	String name;

	void bark() {
		if (size > 60) {
			System.out.println("Woooof! Wooooof!");
		} else if (size > 14) { 
			System.out.println("Ruff! Ruff!");
		} else {
			System.out.println("Yip! yip!");
		}
	
	}
	void bark (int numOfBarks) {
		while (numOfBarks > 0) {
			System.out.println("Ruff!!");
			numOfBarks = numOfBarks -1;
		}
	}
	
}
