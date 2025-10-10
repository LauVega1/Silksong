package strategy;

import entidades.Entidad;
import entidades.TipoEstado;

public class AtaquePedernal implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase * 2;
	}

	@Override
	public void realizarDano(double danoARealizar, Entidad receptor, Entidad emisor) {
		receptor.recibirDano(danoARealizar);
	}

	@Override
	public void efectoDeEstadoAtaque(Entidad receptor, Entidad emisor) {
		receptor.cambiarEstado(TipoEstado.ARDIENDO);
	}

}
