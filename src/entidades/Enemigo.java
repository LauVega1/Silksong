package entidades;

import parte1.EstrategiaAtaque;

public class Enemigo implements Entidad {
	double vidaMaxima;
	double vidaActual;
	double danoBase;
	String nombre;
	String estado;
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
			estado = "Aturdido";
		case ENVENENADO:
			estado = "Envenenado";
		case SANGRANDO:
			estado = "Sangrando";
		case ARDIENDO:
			estado = "Ardiendo";
		default:
			estado = "Normal";
		}
	}

	@Override
	public void atacar(Hornet hornet) {
		if (ataque == null) {
			throw new IllegalStateException("Hornet no tiene estrategia de ataque equipada");
		}

		double danoARealizar = ataque.calcularAtaque(danoBase);
		ataque.realizarDano(danoARealizar, this, hornet);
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

}
