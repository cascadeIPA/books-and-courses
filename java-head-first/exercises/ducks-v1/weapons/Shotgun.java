package weapons;

import behaviors.sound.weapon.WeaponSound;

public class Shotgun extends Weapon {
	public Shotgun(WeaponSound sound) {
		super(sound);
	}
	@Override
	public void attack() {
		System.out.println("Firing Shotgun");
		weaponSound.makeSound();
	}

}
