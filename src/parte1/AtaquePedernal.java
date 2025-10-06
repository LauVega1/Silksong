package parte1;

import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaquePedernal implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase * 2;
	}

	@Override
	public void realizarDano(double danoARealizar, Enemigo enemigo, Hornet hornet) {
		enemigo.recibirDano(danoARealizar);
		enemigo.cambiarEstado(TipoEstado.ARDIENDO);
	}

}
