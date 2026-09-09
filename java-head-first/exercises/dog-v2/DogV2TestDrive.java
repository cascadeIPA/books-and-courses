class DogV2TestDrive {
	public static void main(String[] args) {
		DogV2 one = new DogV2();
		one.size = 70;
		DogV2 two = new DogV2();
		two.size = 8;
		DogV2 three = new DogV2();
		three.size = 35;


		one.bark();
		two.bark();
		three.bark();

		one.bark(3);
	}

}
