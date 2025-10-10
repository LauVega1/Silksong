package entidades;

import strategy.EstrategiaAtaque;

public class Hornet implements Entidad {
	private double vidaActual;
	private double vidaMaxima;
	private double danoBase;
	private double velocidadDeMovimiento;
	private String nombre;
	private String estado;
	private EstrategiaAtaque ataque;

	public Hornet(String nombre, double vida, double danoBase) {
		this.vidaActual = this.vidaMaxima = vida;
		this.danoBase = danoBase;
		this.velocidadDeMovimiento = 1;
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
		ataque.efectoDeEstadoAtaque(enemigo, this);
	}

	public void atacarConMultiplicador(Enemigo enemigo, double multiplicador) {
		if (ataque == null) {
			throw new IllegalStateException("Hornet no tiene estrategia de ataque equipada");
		}

		double danoARealizar = ataque.calcularAtaque(danoBase) * multiplicador;
		ataque.realizarDano(danoARealizar, enemigo, this);
		ataque.efectoDeEstadoAtaque(enemigo, this);
	}

	public void modificarVelocidadDeMovimiento(double velocidadDeMovimiento) {
		this.velocidadDeMovimiento = velocidadDeMovimiento;
	}

	@Override
	public void recibirDano(double danoARealizar) {
		vidaActual -= danoARealizar;
	}

	@Override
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
		case ENVENENADO:
			estado = "Envenenado";
		case SANGRANDO:
			estado = "Sangrando";
		case ARDIENDO:
			estado = "Ardiendo";
		default:
			estado = "Normal";
			break;
		}
	}

	public String getEstado() {
		return estado;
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

	@Override
	public double getVida() {
		return vidaActual;
	}

}
