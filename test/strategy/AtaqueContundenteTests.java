package strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaqueContundenteTests {

	private AtaqueContundente contundente;
	private Hornet hornet;
	private Enemigo enemigo;

	@Before
	public void setUp() {
		contundente = new AtaqueContundente();
		hornet = new Hornet("Hornet", 100, 15);
		enemigo = new Enemigo("Enemigo", 50, 10, null);
	}

	@Test
	public void testCalcularAtaque() {
		double dano = contundente.calcularAtaque(15);
		assertEquals(15, dano, 0.01);
	}

	@Test
	public void testRealizarDano() {
		double vidaInicial = hornet.getVidaActual();
		contundente.realizarDano(10, hornet, enemigo);
		assertEquals(vidaInicial - 10, hornet.getVidaActual(), 0.01);
	}

	@Test
	public void testEfectoAtaqueAturdimiento() {
		contundente.efectoDeEstadoAtaque(enemigo, hornet);
		assertEquals(TipoEstado.ATURDIDO, enemigo.getEstado());
	}
}