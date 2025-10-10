package factoryMethod;

import entidades.Enemigo;
import strategy.EstrategiaAtaque;

public class Trivial extends Enemigo {

	public Trivial(String nombre, double vida, double danoBase, EstrategiaAtaque ataque) {
		super(nombre, vida, danoBase, ataque);
	}

}
