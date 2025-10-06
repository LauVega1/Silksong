package entidades;

import parte1.EstrategiaAtaque;

public class Hornet implements Entidad {
	private double vidaActual;
	private double vidaMaxima;
	private double danoBase;
	private String nombre;
	private String estado;
	private EstrategiaAtaque ataque;

	public Hornet(String nombre, double vida, double danoBase) {
		this.vidaActual = this.vidaMaxima = vida;
		this.danoBase = danoBase;
		this.nombre = nombre;
		this.estado = "Normal";
	}

	// Constructor de copia
	public Hornet(Hornet hornet) {
		this.vidaActual = hornet.getVidaActual();
		this.vidaMaxima = hornet.getVidaMaxima();
		this.danoBase = hornet.getDanoBase();
		this.nombre = hornet.getNombre();
		this.ataque = hornet.ataque;
		this.estado = hornet.estado;
	}

	public void equiparAtaque(EstrategiaAtaque ataque) {
		this.ataque = ataque;
	}

	@Override
	public void atacar(Enemigo enemigo) {
		if (ataque == null) {
			throw new IllegalStateException("Hornet no tiene estrategia de ataque equipada");
		}

		double danoARealizar = ataque.calcularAtaque(danoBase);
		ataque.realizarDano(danoARealizar, enemigo, this);
	}

	@Override
	public void recibirDano(double danoARealizar) {
		vidaActual -= danoARealizar;
	}

	public void recuperarVida(double vidaRecuperada) {
		if (this.vidaActual + vidaRecuperada <= vidaMaxima)
			this.vidaActual += vidaRecuperada;
		else {
			this.vidaActual = vidaMaxima;
		}
	}

	@Override
	public void cambiarEstado(TipoEstado tipo) {
		switch (tipo) {
		case ATURDIDO:
			estado = "Aturdido";
			break;
		case SANGRANDO:
			estado = "Sangrando";
			break;
		default:
			estado = "Normal";
		}
	}

	public String getNombre() {
		return nombre;
	}

	public double getDanoBase() {
		return danoBase;
	}

	public double getVidaActual() {
		return vidaActual;
	}

	public double getVidaMaxima() {
		return vidaMaxima;
	}

	public boolean estaViva() {
		return vidaActual > 0 ? true : false;
	}

	@Override
	public void atacar(Hornet hornet) {
		return;
	}

}
