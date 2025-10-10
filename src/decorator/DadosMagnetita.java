package decorator;

import java.util.Random;
import entidades.Hornet;

public class DadosMagnetita extends EntidadItemDecorator {
	private Random random = new Random();

	public DadosMagnetita(Hornet hornet) {
		super(hornet);
	}

	@Override
	public void recibirDano(double danoARealizar) {
		if (random.nextInt(7) == 0) {
			System.out.println(hornetDecorator.getNombre() + " Esquivo el ataque!");
		} else {
			hornetDecorator.recibirDano(danoARealizar);
		}
	}
}