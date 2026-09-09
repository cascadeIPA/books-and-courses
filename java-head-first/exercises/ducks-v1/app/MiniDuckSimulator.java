package app;


import ducks.MallardDuck;
import ducks.ModelDuck;
import behaviors.fly.FlyRocketPower;
import ducks.Duck;
import artifacts.DuckCaller;
import humans.*;
import weapons.*;
import behaviors.sound.weapon.*;


public class MiniDuckSimulator {
	public static void main(String[] args){
		final Duck malardo = new MallardDuck();
		malardo.performQuack();
		malardo.performFly();
		malardo.display();

		/*
		Artifact whistle = new ArtifactDuckCaller();
		whistle.performBeep();
		whistle.performFlashing();
		whistle.shake();
		whistle.doThingy();
		whistle.display();
		*/

		final Duck modelo = new ModelDuck();
		modelo.performFly();
		modelo.setFlyBehavior(new FlyRocketPower());
		modelo.performFly();
		modelo.performQuack();
		modelo.display();

		final Hunter hunter = new Hunter("Joe");
		hunter.display();
		hunter.useArtifact(new DuckCaller());

		hunter.useWeapon(new Shotgun(new Boom()));
		hunter.useWeapon(new Rifle(new Pow()));

		final Villager villager = new Villager("Anna");
		villager.display();

		final NetTrap net = new NetTrap(new TrapSnap());
		villager.useWeapon(net);
		if (malardo instanceof MallardDuck) {
		    ((MallardDuck) malardo).setTrapped(true);
		    malardo.performQuack(); // Will output the trapped message
		}
	}
}
