package strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaquePedernalTests {
    
    private AtaquePedernal pedernal;
    private Hornet hornet;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        pedernal = new AtaquePedernal();
        hornet = new Hornet("Hornet", 100, 15);
        enemigo = new Enemigo("Enemigo", 50, 10, null);
    }
    
    @Test
    public void testCalcularAtaqueDobleDano() {
        double dano = pedernal.calcularAtaque(15);
        assertEquals(30, dano, 0.01);
    }
    
    @Test
    public void testRealizarDanoConEstado() {
        double vidaInicial = enemigo.getVidaActual();
        pedernal.realizarDano(20, enemigo, hornet);
        assertEquals(vidaInicial - 20, enemigo.getVidaActual(), 0.01);
    }
    
    @Test
    public void testEfectoAtaqueQuemadura() {
        pedernal.efectoDeEstadoAtaque(enemigo, hornet);
        assertEquals(TipoEstado.ARDIENDO, enemigo.getEstado());
    }
}