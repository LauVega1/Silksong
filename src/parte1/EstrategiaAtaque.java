package parte1;

import entidades.Enemigo;
import entidades.Hornet;

public interface EstrategiaAtaque {
	public double calcularAtaque(double danoBase);

	public void realizarDano(double danoARealizar, Enemigo enemigo, Hornet hornet);

	// public void efectoAtaque(Entidad entidad);
	/**
	 * entidad.cambiarEstado(TipoEstado."estado");
	 * 
	 */
}
