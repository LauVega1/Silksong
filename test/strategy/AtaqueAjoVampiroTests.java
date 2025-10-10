package strategy;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import entidades.Enemigo;
import entidades.Hornet;
import entidades.TipoEstado;

public class AtaqueAjoVampiroTests {
    
    private AtaqueAjoVampiro ajoVampiro;
    private Hornet hornet;
    private Enemigo enemigo;
    
    @Before
    public void setUp() {
        ajoVampiro = new AtaqueAjoVampiro();
        hornet = new Hornet("Hornet", 100, 20);
        enemigo = new Enemigo("Vampiro", 50, 10, null);
    }
    
    @Test
    public void testCalcularAtaque() {
        double dano = ajoVampiro.calcularAtaque(20);
        assertEquals(20, dano, 0.01);
    }
    
    @Test
    public void testRealizarDanoRoboVida() {
        double vidaInicialHornet = hornet.getVidaActual();
        double vidaInicialEnemigo = enemigo.getVidaActual();
        
        ajoVampiro.realizarDano(15, enemigo, hornet);
        
        assertEquals(vidaInicialEnemigo - 15, enemigo.getVidaActual(), 0.01);
        assertEquals(vidaInicialHornet, hornet.getVidaActual(), 0.01);
    }
    
    @Test
    public void testRealizarDanoRoboVidaCompleto() {
        hornet.recibirDano(50); // Hornet a 50 de vida
        double vidaInicialHornet = hornet.getVidaActual();
        
        ajoVampiro.realizarDano(30, enemigo, hornet);
        
        assertEquals(vidaInicialHornet + 15, hornet.getVidaActual(), 0.01);
    }
    
    @Test
    public void testEfectoAtaqueSinEfecto() {
        ajoVampiro.efectoDeEstadoAtaque(enemigo, hornet);
        assertEquals(TipoEstado.NORMAL, enemigo.getEstado());
    }
}