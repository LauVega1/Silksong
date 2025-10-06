package entidades;

import parte1.EstrategiaAtaque;

public class pruebaEntidad {
	protected double vidaActual;
	private double vidaMaxima;
	private double danoBase;
	private String nombre;
	private String estado;
	protected EstrategiaAtaque ataque;
	
	
	public pruebaEntidad(double vidaActual, double vidaMaxima, double danoBase, String nombre, String estado,
			EstrategiaAtaque ataque) {
		this.vidaActual = vidaActual;
		this.vidaMaxima = vidaMaxima;
		this.danoBase = danoBase;
		this.nombre = nombre;
		this.estado = estado;
		this.ataque = ataque;
	}

	public pruebaEntidad (String nombre, double vida, double vidaMaxima, double danoBase) {
		this.vidaActual = vida;
		this.vidaMaxima = vidaMaxima;
		this.danoBase = danoBase;
		this.nombre = nombre;
	}

	public void recibirDano(double danoARealizar) {
		vidaActual -= danoARealizar;
	}
	
	public double getVida() {
		return vidaActual;
	}

	public double getVidaMaxima() {
		return vidaMaxima;
	}

	public String getNombre() {
		return nombre;
	}
	
	public boolean estaVivo() {
		return vidaMaxima > 0 ? true : false;
	}
	
	public void equiparAtaque(EstrategiaAtaque ataque) {
		this.ataque = ataque;
	}
	
	public void cambiarEstado(TipoEstado tipo) {
		switch(tipo) {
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

	public double getDanoBase() {
		return danoBase;
	}
}
