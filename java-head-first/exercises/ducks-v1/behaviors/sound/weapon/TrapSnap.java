package behaviors.sound.weapon;

public class TrapSnap implements WeaponSound {
	@Override
	public void makeSound() {
		System.out.println("Snap -- Net trap activated");
	}
}
