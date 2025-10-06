package parte1;

import entidades.Enemigo;
import entidades.Hornet;

public class AtaqueAjoVampiro implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase;
	}

	@Override
	public void realizarDano(double danoARealizar, Enemigo enemigo, Hornet hornet) {
		/**
		 * if (enemigo.getVida() >= danoARealizar) { hornet.recuperarVida(danoARealizar
		 * / 2); } else if (enemigo.getVida() < danoARealizar) {
		 * hornet.recuperarVida(enemigo.getVida() / 2); }
		 */
		double danoInfligido = Math.min(enemigo.getVida(), danoARealizar);
		enemigo.recibirDano(danoARealizar);
		hornet.recuperarVida(danoInfligido / 2.0);
	}

}
