import java.util.ArrayList;

class SimpleStartup {
	private int[] locationCells;
	private int numOfHits = 0;
	ArrayList<Integer>  burnt = new ArrayList<>();

	public void setLocationCells(int[] locs) {
		locationCells = locs;
	
	}


	public String checkYourself(int guess) {
		String result = "miss";
		if (burnt.contains(guess)) {	
			System.out.println("Already tried that guess...");
			result = "Try another one!";
		} else {
			burnt.add(guess);
			for (int cell : locationCells) {
				if (guess == cell) {
					result = "hit";
					numOfHits++;
					break;
				}
			}
		}

		if (numOfHits == locationCells.length) {
			result = "kill";
		}

		System.out.println(result);
		return result;
	}
}
