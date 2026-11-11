package mg.eni.triangle;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * TP2 - Tests unitaires executes par Jenkins (mvn test).
 */
public class TriangleTest {

    @Test
    public void triangleEquilateral() {
        Triangle t = new Triangle(3, 3, 3);
        assertTrue(t.estValide());
        assertEquals("equilateral", t.type());
    }

    @Test
    public void triangleIsocele() {
        Triangle t = new Triangle(5, 5, 8);
        assertTrue(t.estValide());
        assertEquals("isocele", t.type());
    }

    @Test
    public void triangleScalene() {
        Triangle t = new Triangle(3, 4, 5);
        assertTrue(t.estValide());
        assertEquals("scalene", t.type());
    }

    @Test
    public void triangleInvalide() {
        Triangle t = new Triangle(1, 1, 10);
        assertFalse(t.estValide());
        assertEquals("invalide", t.type());
    }

    @Test
    public void coteNegatifEstInvalide() {
        Triangle t = new Triangle(-3, 4, 5);
        assertFalse(t.estValide());
    }

    @Test
    public void perimetre() {
        assertEquals(12.0, new Triangle(3, 4, 5).perimetre(), 0.0001);
    }

    @Test
    public void aireTriangleRectangle() {
        // 3-4-5 : aire = (3 * 4) / 2 = 6
        assertEquals(6.0, new Triangle(3, 4, 5).aire(), 0.0001);
    }
}
