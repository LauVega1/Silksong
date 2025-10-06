package parte2;

import entidades.Enemigo;
import parte1.EstrategiaAtaque;

public class Tanque extends Enemigo {

	public Tanque(String nombre, double vida, double danoBase, EstrategiaAtaque ataque) {
		super(nombre, vida, danoBase, ataque);
	}

}
