package behaviors.sound.weapon;

public class Pow implements WeaponSound {
	@Override
	public void makeSound() {
		System.out.println("POW!! (Rifle fired)");
	}
}
