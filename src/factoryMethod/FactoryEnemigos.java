package factoryMethod;

import entidades.Enemigo;

public interface FactoryEnemigos {
	public abstract Enemigo crearEnemigo(TipoEnemigo tipo);
}
