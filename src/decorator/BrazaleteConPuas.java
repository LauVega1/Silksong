package decorator;

import entidades.Enemigo;
import entidades.Hornet;

public class BrazaleteConPuas extends EntidadItemDecorator {

	public BrazaleteConPuas(Hornet hornet) {
		super(hornet);
	}

	@Override
	public void recibirDano(double danoRecibido) {
		hornetDecorator.recibirDano(danoRecibido * 2);
	}

	@Override
	public void atacar(Enemigo enemigo) {
		double multiplicador = 2;
		hornetDecorator.atacarConMultiplicador(enemigo, multiplicador);
	}
}