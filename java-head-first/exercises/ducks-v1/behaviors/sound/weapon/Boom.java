package behaviors.sound.weapon;

public class Boom implements WeaponSound {
	@Override
	public void makeSound() {
		System.out.println("Boom! (Shotgun fired)");
	}
} 
