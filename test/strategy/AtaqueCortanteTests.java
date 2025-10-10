package strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaqueCortanteTests {
    
    private AtaqueCortante cortante;
    private Hornet hornet;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        cortante = new AtaqueCortante();
        hornet = new Hornet("Hornet", 100, 15);
        enemigo = new Enemigo("Enemigo", 50, 10, null);
    }
    
    @Test
    public void testCalcularAtaque() {
        double dano = cortante.calcularAtaque(12);
        assertEquals(12, dano, 0.01);
    }
    
    @Test
    public void testRealizarDano() {
        double vidaInicial = hornet.getVidaActual();
        cortante.realizarDano(8, hornet, enemigo);
        assertEquals(vidaInicial - 8, hornet.getVidaActual(), 0.01);
    }
    
    @Test
    public void testEfectoAtaqueSangrado() {
        cortante.efectoDeEstadoAtaque(enemigo, hornet);
        assertEquals(TipoEstado.SANGRANDO, enemigo.getEstado());
    }
}