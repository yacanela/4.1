package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuadraticTrinomialTest {

    @Test
    void testTwoRoots() {
        // x^2 - 5x + 6 = 0 -> корни 3 и 2
        QuadraticTrinomial qt = new QuadraticTrinomial(1, -5, 6);
        double[] roots = qt.solve();
        assertEquals(2, roots.length);
        // Проверяем наличие обоих корней (порядок может быть разным)
        assertTrue(roots[0] == 3 || roots[1] == 3);
        assertTrue(roots[0] == 2 || roots[1] == 2);
    }

    @Test
    void testOneRoot() {
        // x^2 - 4x + 4 = 0 -> корень 2
        QuadraticTrinomial qt = new QuadraticTrinomial(1, -4, 4);
        double[] roots = qt.solve();
        assertEquals(1, roots.length);
        assertEquals(2.0, roots[0], 0.0001);
    }

    @Test
    void testNoRoots() {
        // x^2 + 0x + 1 = 0 -> корней нет
        QuadraticTrinomial qt = new QuadraticTrinomial(1, 0, 1);
        double[] roots = qt.solve();
        assertEquals(0, roots.length);
    }

    @Test
    void testInvalidCoefficient() {
        // Проверка: 'a' не может быть 0
        assertThrows(IllegalArgumentException.class, () -> new QuadraticTrinomial(0, 1, 1));
    }
}