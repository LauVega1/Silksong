package decorator;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import strategy.AtaquePedernal;
import strategy.AtaquePerforante;

public class BrazaleteConPuasTests {
    
    private Hornet hornet;
    private BrazaleteConPuas hornetConBrazalete;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        hornet = new Hornet("Hornet", 100, 15);
        hornetConBrazalete = new BrazaleteConPuas(hornet);
        enemigo = new Enemigo("Aspid", 50, 10, new AtaquePerforante());
    }
    
    @Test
    public void testRecibirDanoDoble() {
        double vidaInicial = hornetConBrazalete.getVidaActual();
        hornetConBrazalete.recibirDano(10);
        assertEquals(vidaInicial - 20, hornetConBrazalete.getVidaActual(), 0.01);
    }
    
    @Test
    public void testAtacarDobleDano() {
        hornetConBrazalete.equiparAtaque(new AtaquePedernal());
        double vidaInicialEnemigo = enemigo.getVidaActual();
        hornetConBrazalete.atacar(enemigo);
        
        // El daño debería ser el doble del normal
        assertTrue(enemigo.getVidaActual() < vidaInicialEnemigo - 10);
    }
    
    @Test
    public void testMetodosDelegados() {
        // Verificar que los métodos se delegan correctamente
        assertEquals("Hornet", hornetConBrazalete.getNombre());
        assertEquals(15, hornetConBrazalete.getDanoBase(), 0.01);
        assertEquals(100, hornetConBrazalete.getVidaMaxima(), 0.01);
    }
}