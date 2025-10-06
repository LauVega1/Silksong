package parte2;

import entidades.Enemigo;

public interface FactoryEnemigos {
	public abstract Enemigo crearEnemigo(TipoEnemigo tipo);
}
