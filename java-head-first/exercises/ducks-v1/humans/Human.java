package humans;

import weapons.Weapon;
import artifacts.Artifact;

public abstract class Human {

	private String name;

	public Human(String name) {
		this.name = name;
	}

	public abstract void display();

	public void useArtifact(Artifact artifact) {
		artifact.performBeep();
		artifact.performFlash();
		artifact.shake();
		artifact.doThingy();
	}

	public void useWeapon(Weapon weapon) {
		weapon.attack();
	}
	
	public String getName() {
	return name;
	}
}

