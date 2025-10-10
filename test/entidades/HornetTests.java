package entidades;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import strategy.AtaquePerforante;

public class HornetTests {
    
    private Hornet hornet;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        hornet = new Hornet("Hornet", 100, 15);
        enemigo = new Enemigo("Aspid", 50, 10, new AtaquePerforante());
    }
    
    @Test
    public void testCreacionHornet() {
        assertEquals("Hornet", hornet.getNombre());
        assertEquals(100, hornet.getVidaActual(), 0.01);
        assertEquals(100, hornet.getVidaMaxima(), 0.01);
        assertEquals(15, hornet.getDanoBase(), 0.01);
        assertTrue(hornet.estaViva());
    }
    
    @Test
    public void testRecibirDano() {
        hornet.recibirDano(25);
        assertEquals(75, hornet.getVidaActual(), 0.01);
        assertTrue(hornet.estaViva());
    }
    
    @Test
    public void testRecibirDanoMortal() {
        hornet.recibirDano(100);
        assertEquals(0, hornet.getVidaActual(), 0.01);
        assertFalse(hornet.estaViva());
    }
    
    @Test
    public void testRecuperarVida() {
        hornet.recibirDano(40);
        hornet.recuperarVida(20);
        assertEquals(80, hornet.getVidaActual(), 0.01);
    }
    
    @Test
    public void testRecuperarVidaNoExcedeMaximo() {
        hornet.recibirDano(10);
        hornet.recuperarVida(20);
        assertEquals(100, hornet.getVidaActual(), 0.01);
    }
    
    @Test
    public void testCambiarEstado() {
        hornet.cambiarEstado(TipoEstado.ATURDIDO);
        hornet.cambiarEstado(TipoEstado.SANGRANDO);
        // Verificar que no lanza excepciones
    }
    
    @Test
    public void testConstructorCopia() {
        hornet.equiparAtaque(new AtaquePerforante());
        Hornet copia = new Hornet(hornet);
        
        assertEquals(hornet.getVidaActual(), copia.getVidaActual(), 0.01);
        assertEquals(hornet.getVidaMaxima(), copia.getVidaMaxima(), 0.01);
        assertEquals(hornet.getNombre(), copia.getNombre());
    }
    
    @Test(expected = IllegalStateException.class)
    public void testAtacarSinEstrategia() {
        Hornet hornetSinAtaque = new Hornet("Sin Ataque", 100, 10);
        hornetSinAtaque.atacar(enemigo);
    }
}