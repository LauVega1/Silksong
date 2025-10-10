package decorator;

import entidades.Hornet;

public class TobillerasDeVelocidad extends EntidadItemDecorator {

	public TobillerasDeVelocidad(Hornet hornet) {
		super(hornet);
	}

	public void modificarVelocidadDeMovimiento(double velocidadDeMovimiento) {
		hornetDecorator.modificarVelocidadDeMovimiento(velocidadDeMovimiento);
	}

}
