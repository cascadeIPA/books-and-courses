package weapons;

import behaviors.sound.weapon.WeaponSound;

public class NetTrap extends Weapon {
	public NetTrap(WeaponSound sound) {
		super(sound);
	}

	@Override
	public void attack() {
		System.out.println("Throwing Net: ");
		weaponSound.makeSound();
	}
}
