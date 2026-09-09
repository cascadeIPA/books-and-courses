package artifacts;

import behaviors.flash.FlashBehavior;
import behaviors.shake.ShakeBehavior;
import behaviors.sound.beep.BeepBehavior;

public abstract class Artifact {
	private FlashBehavior flashBehavior;
	private BeepBehavior beepBehavior;
	private ShakeBehavior shakeBehavior;

	public Artifact() {
	}

	public void display() {
		System.out.println("I am some sort of non-specified  artifact :0");
	}

	public void performBeep() {
		beepBehavior.beep();	
	}

	public void performFlash() {
		flashBehavior.flash();
	}
	public abstract void doThingy();

	public void shake() {
		shakeBehavior.shake();
	}

	public void stayStill() {
		System.out.println("Bet anyone can do this :D");
	}

	public void setBeepBehavior(BeepBehavior bb) {
		beepBehavior = bb;
	}

	public void setFlashBehavior(FlashBehavior fb) {
		flashBehavior = fb;
	}
	public void setShakeBehavior(ShakeBehavior sb) {
		shakeBehavior = sb;
	}
	public BeepBehavior getBeepBehavior() {
		return beepBehavior;
	}
	public FlashBehavior getFlashBehavior() {
		return flashBehavior;
	}
	public ShakeBehavior getShakeBehavior() {
		return shakeBehavior;
	}
}
