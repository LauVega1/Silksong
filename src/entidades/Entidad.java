package entidades;

import parte1.EstrategiaAtaque;

public interface Entidad {
	public void atacar(Enemigo enemigo);

	public void atacar(Hornet hornet);

	public void cambiarEstado(TipoEstado tipo);

	public void recibirDano(double danoARealizar);

	public void equiparAtaque(EstrategiaAtaque ataque);
}
