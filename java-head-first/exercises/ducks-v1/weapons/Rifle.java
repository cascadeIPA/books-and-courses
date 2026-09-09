package weapons;

import behaviors.sound.weapon.WeaponSound;

public class Rifle extends Weapon {
	public Rifle(WeaponSound sound) {
		super(sound);
	}
	@Override
	public void attack() {
		System.out.println("Firing Rifle! : ");
		weaponSound.makeSound();
	}

}
