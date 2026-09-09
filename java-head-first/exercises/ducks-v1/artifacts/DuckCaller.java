package artifacts;

import behaviors.sound.beep.DuckCall;
import behaviors.flash.FlashStrobeLight;
import behaviors.shake.ShakeSmoothly;

public class DuckCaller extends Artifact {
	public DuckCaller(){
		setBeepBehavior(new DuckCall());
		setFlashBehavior(new FlashStrobeLight());
		setShakeBehavior(new ShakeSmoothly());

	}
	@Override
	public void display(){
		System.out.println("I'm a faulty duck caller, but from times to times i work.");
	}
	@Override
	public void doThingy() {
		System.out.println("Watch me do The Thingy!");
	}

}
