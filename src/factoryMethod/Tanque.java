package factoryMethod;

import entidades.Enemigo;
import strategy.EstrategiaAtaque;

public class Tanque extends Enemigo {

	public Tanque(String nombre, double vida, double danoBase, EstrategiaAtaque ataque) {
		super(nombre, vida, danoBase, ataque);
	}

}
