package parte3;

import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public abstract class EntidadItemDecorator extends Hornet {
	protected Hornet hornetDecorator;

	public EntidadItemDecorator(Hornet hornet) {
		super(hornet);
		this.hornetDecorator = hornet;
	}

	@Override
	public void atacar(Enemigo enemigo) {
		hornetDecorator.atacar(enemigo);
	}

	@Override
	public void cambiarEstado(TipoEstado tipo) {
		hornetDecorator.cambiarEstado(tipo);
	}

	@Override
	public void recibirDano(double danoARealizar) {
		hornetDecorator.recibirDano(danoARealizar);
	}

	// Delegar los métodos getters al hornetDecorator
	@Override
	public String getNombre() {
		return hornetDecorator.getNombre();
	}

	@Override
	public double getDanoBase() {
		return hornetDecorator.getDanoBase();
	}

	@Override
	public double getVidaActual() {
		return hornetDecorator.getVidaActual();
	}

	@Override
	public double getVidaMaxima() {
		return hornetDecorator.getVidaMaxima();
	}

	@Override
	public boolean estaViva() {
		return hornetDecorator.estaViva();
	}

	@Override
	public void equiparAtaque(parte1.EstrategiaAtaque ataque) {
		hornetDecorator.equiparAtaque(ataque);
	}

	@Override
	public void recuperarVida(double vidaRecuperada) {
		hornetDecorator.recuperarVida(vidaRecuperada);
	}
}