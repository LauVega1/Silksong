package factoryMethod;

import entidades.Enemigo;
import strategy.EstrategiaAtaque;

public class Boss extends Enemigo {

	public Boss(String nombre, double vida, double danoBase, EstrategiaAtaque ataque) {
		super(nombre, vida, danoBase, ataque);
	}

}
