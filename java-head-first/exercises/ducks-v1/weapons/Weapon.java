package weapons;

import behaviors.sound.weapon.WeaponSound;

public abstract class Weapon {
	protected WeaponSound weaponSound;

	public Weapon(WeaponSound sound) {
		this.weaponSound = sound;
	}

	public abstract void attack();
}
