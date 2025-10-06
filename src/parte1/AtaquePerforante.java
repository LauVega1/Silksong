package parte1;

import entidades.Enemigo;
import entidades.Hornet;

public class AtaquePerforante implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase;
	}

	@Override
	public void realizarDano(double danoARealizar, Enemigo enemigo, Hornet hornet) {
		hornet.recibirDano(danoARealizar);
		hornet.cambiarEstado(null);
	}

}
