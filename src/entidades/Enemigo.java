package entidades;

import strategy.EstrategiaAtaque;

public class Enemigo implements Entidad {
	double vidaMaxima;
	double vidaActual;
	double danoBase;
	String nombre;
	TipoEstado estado;
	EstrategiaAtaque ataque;

	public Enemigo(String nombre, double vida, double danoBase, EstrategiaAtaque ataque) {
		this.vidaMaxima = vida;
		this.vidaActual = vida;
		this.danoBase = danoBase;
		this.nombre = nombre;
		this.ataque = ataque;
	}

	public double getVida() {
		return vidaMaxima;
	}

	@Override
	public void recibirDano(double danoRecibido) {
		this.vidaActual -= danoRecibido;
	}

	@Override
	public void cambiarEstado(TipoEstado tipo) {
		switch (tipo) {
		case ATURDIDO:
			estado = tipo;
		case ENVENENADO:
			estado = tipo;
		case SANGRANDO:
			estado = tipo;
		case ARDIENDO:
			estado = tipo;
		default:
			estado = tipo;
			break;
		}
	}

	public TipoEstado getEstado() {
		return estado;
	}

	@Override
	public void atacar(Hornet hornet) {
		if (ataque == null) {
			throw new IllegalStateException("Hornet no tiene estrategia de ataque equipada");
		}

		double danoARealizar = ataque.calcularAtaque(danoBase);
		ataque.realizarDano(danoARealizar, hornet, this);
		ataque.efectoDeEstadoAtaque(hornet, this);
	}

	@Override
	public void atacar(Enemigo enemigo) {
		return;
	}

	public boolean estaVivo() {
		return vidaActual > 0 ? true : false;
	}

	public String getNombre() {
		return nombre;
	}

	public double getVidaMaxima() {
		return vidaMaxima;
	}

	public double getDano() {
		return danoBase;
	}

	public double getVidaActual() {
		return vidaActual;
	}

	@Override
	public void equiparAtaque(EstrategiaAtaque ataque) {
		this.ataque = ataque;
	}

	@Override
	public void recuperarVida(double vidaRecuperada) {
		if (this.vidaActual + vidaRecuperada <= vidaMaxima)
			this.vidaActual += vidaRecuperada;
		else {
			this.vidaActual = vidaMaxima;
		}
	}

}
