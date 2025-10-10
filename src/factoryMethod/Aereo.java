package factoryMethod;

import entidades.Enemigo;
import strategy.EstrategiaAtaque;

public class Aereo extends Enemigo {

	public Aereo(String nombre, double vida, double danoBase, EstrategiaAtaque ataque) {
		super(nombre, vida, danoBase, ataque);
	}

}
