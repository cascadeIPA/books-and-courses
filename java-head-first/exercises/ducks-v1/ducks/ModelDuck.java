package ducks; 

import behaviors.fly.FlyNoWay;
import behaviors.sound.quack.MuteQuack;

public class ModelDuck extends Duck {
	public ModelDuck() {
		setFlyBehavior(new FlyNoWay());
		setQuackBehavior(new MuteQuack());
	}

	@Override
	public void display(){
		System.out.println("Im a model Duck!");
	}
}
