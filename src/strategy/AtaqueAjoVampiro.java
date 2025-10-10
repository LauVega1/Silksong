package strategy;

import entidades.Entidad;
import entidades.TipoEstado;

public class AtaqueAjoVampiro implements EstrategiaAtaque {

	@Override
	public double calcularAtaque(double danoBase) {
		return danoBase;
	}

	@Override
	public void realizarDano(double danoARealizar, Entidad receptor, Entidad emisor) {
		double danoARecuperar = Math.min(danoARealizar, receptor.getVida());
		receptor.recibirDano(danoARealizar);
		emisor.recuperarVida(danoARecuperar / 2.0);
	}

	@Override
	public void efectoDeEstadoAtaque(Entidad receptor, Entidad emisor) {
		receptor.cambiarEstado(TipoEstado.NORMAL);
		return;
	}
	
}
