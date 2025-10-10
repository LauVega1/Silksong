package factoryMethod;

import entidades.Enemigo;
import strategy.AtaqueContundente;
import strategy.AtaqueCortante;
import strategy.AtaquePerforante;

public class FactoryCloacas implements FactoryEnemigos {

	@Override
	public Enemigo crearEnemigo(TipoEnemigo tipo) {
		switch (tipo) {
		case AEREO:
			return new Aereo("Aereo Cloaca", 16, 15, new AtaqueCortante());
		case BOSS:
			return new Boss("Boss Cloaca", 60.0, 20.0, new AtaquePerforante());
		case TANQUE:
			return new Tanque("Tanque Cloaca", 60, 10, new AtaqueContundente());
		case TRIVIAL:
			return new Trivial("Trivial Cloaca", 50, 20, new AtaqueCortante());
		default:
			return null;
		}
	}
}
