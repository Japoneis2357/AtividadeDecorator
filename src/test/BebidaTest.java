package test;

import main.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BebidaTest {
    Bebida bebida;

    @BeforeEach
    void setUp(){
        bebida = new ChocolateQuente();
    }
    @Test
    public void deveRetornar10ParaChocolateQuente(){
        assertEquals(10, bebida.getPreco());
    }
    @Test
    public void deveRetornarChocolateQuente(){
        assertEquals("Chocolate quente", bebida.getDescricao());
    }

    @Test
    public void deveRetornar15ParaChocolateQuenteComChantilly(){
        bebida = new Chantilly(bebida);
        assertEquals(15, bebida.getPreco());
    }
    @Test
    public void deveRetornarChocolateQuenteComChantilly(){
        bebida = new Chantilly(bebida);
        assertEquals("Chocolate quente, chantilly", bebida.getDescricao());
    }

    @Test
    public void deveRetornar13ParaChocolateQuenteComCanela(){
        bebida = new Canela(bebida);
        assertEquals(13, bebida.getPreco());
    }
    @Test
    public void deveRetornarChocolateQuenteComCanela(){
        bebida = new Canela(bebida);
        assertEquals("Chocolate quente, canela", bebida.getDescricao());
    }

    @Test
    public void deveRetornar18ParaChocolateQuenteComChantillyECanela(){
        bebida = new Chantilly(bebida);
        bebida = new Canela(bebida);
        assertEquals(18, bebida.getPreco());
    }
    @Test
    public void deveRetornarChocolateQuenteComChantillyECanela(){
        bebida = new Chantilly(bebida);
        bebida = new Canela(bebida);
        assertEquals("Chocolate quente, chantilly, canela", bebida.getDescricao());
    }
}
