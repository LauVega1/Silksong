package entidades;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import strategy.AtaquePerforante;

public class EnemigoTests {
    
    private Enemigo enemigo;
    private Hornet hornet;
    
    @Before
    public void setUp() {
        enemigo = new Enemigo("Aspid Cazador", 80, 12, new AtaquePerforante());
        hornet = new Hornet("Hornet", 100, 15);
    }
    
    @Test
    public void testCreacionEnemigo() {
        assertEquals("Aspid Cazador", enemigo.getNombre());
        assertEquals(80, enemigo.getVidaMaxima(), 0.01);
        assertEquals(80, enemigo.getVidaActual(), 0.01);
        assertEquals(12, enemigo.getDano(), 0.01);
        assertTrue(enemigo.estaVivo());
    }
    
    @Test
    public void testRecibirDano() {
        enemigo.recibirDano(30);
        assertEquals(50, enemigo.getVidaActual(), 0.01);
        assertTrue(enemigo.estaVivo());
    }
    
    @Test
    public void testRecibirDanoMortal() {
        enemigo.recibirDano(80);
        assertEquals(0, enemigo.getVidaActual(), 0.01);
        assertFalse(enemigo.estaVivo());
    }
    
    @Test
    public void testRecuperarVida() {
        enemigo.recibirDano(40);
        enemigo.recuperarVida(20);
        assertEquals(60, enemigo.getVidaActual(), 0.01);
    }
    
    @Test
    public void testRecuperarVidaNoExcedeMaximo() {
        enemigo.recibirDano(10);
        enemigo.recuperarVida(20);
        assertEquals(80, enemigo.getVidaActual(), 0.01);
    }
    
    @Test
    public void testCambiarEstado() {
        enemigo.cambiarEstado(TipoEstado.ATURDIDO);
        enemigo.cambiarEstado(TipoEstado.ENVENENADO);
        enemigo.cambiarEstado(TipoEstado.SANGRANDO);
        enemigo.cambiarEstado(TipoEstado.ARDIENDO);
        // Verificar que no lanza excepciones
    }
    
    @Test
    public void testAtacarHornet() {
        double vidaInicialHornet = hornet.getVidaActual();
        enemigo.atacar(hornet);
        assertTrue(hornet.getVidaActual() < vidaInicialHornet);
    }
    
    @Test(expected = IllegalStateException.class)
    public void testAtacarSinEstrategia() {
        Enemigo enemigoSinAtaque = new Enemigo("Sin Ataque", 50, 10, null);
        enemigoSinAtaque.atacar(hornet);
    }
    
    @Test
    public void testAtacarOtroEnemigoNoHaceNada() {
        Enemigo otroEnemigo = new Enemigo("Otro", 50, 5, null);
        // No debería lanzar excepción
        enemigo.atacar(otroEnemigo);
    }
}