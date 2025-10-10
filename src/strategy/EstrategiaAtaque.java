package strategy;

import entidades.Entidad;

public interface EstrategiaAtaque {
	public double calcularAtaque(double danoBase);

	public void realizarDano(double danoARealizar, Entidad receptor, Entidad emisor);

	public void efectoDeEstadoAtaque(Entidad receptor, Entidad emisor);

}
