package strategy;

import entidades.Entidad;
import entidades.TipoEstado;

public class AtaquePerforante implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase;
	}

	@Override
	public void realizarDano(double danoARealizar, Entidad receptor, Entidad emisor) {
		receptor.recibirDano(danoARealizar);
	}

	@Override
	public void efectoDeEstadoAtaque(Entidad receptor, Entidad emisor) {
		receptor.cambiarEstado(TipoEstado.NORMAL);
		return;
	}

}
