package ducks;

import behaviors.fly.FlyWithWings;
import behaviors.sound.quack.Quack;

public class MallardDuck extends Duck {
	
	private boolean isTrapped = false;

	public MallardDuck(){
		setQuackBehavior(new Quack());
		setFlyBehavior(new FlyWithWings());
	}
	@Override
	public void performQuack() {
		if (isTrapped) { 
			System.out.println("Damn, I'm a trapped Mallard Duck");
		} else {
			getQuackBehavior().quack();
		}
	}

	@Override
	public void display(){
		System.out.println("Im a real Mallard Duck");
	}

	public void setTrapped(boolean trapped) {
		this.isTrapped = trapped;
	}
	public boolean isTrapped() {
		return isTrapped;
	}
}
