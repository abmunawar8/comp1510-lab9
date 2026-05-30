package ca.bcit.comp1510.lab09;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ComplexTest {
    private static final double TOL = 1e-9;

    @Test
    void testPolarComplex() {
        // radius = sqrt(2), angle = (pi)/4 gives (1, 1)
        Complex z = Complex.polarComplex(Math.sqrt(2), Math.PI / 4);
        assertEquals(1.0, z.re(), TOL);
        assertEquals(1.0, z.im(), TOL);
    }

    @Test
    void testAbs() {
        Complex z = new Complex(3, 4);
        assertEquals(5.0, z.abs(), TOL);
    }

    @Test
    void testArg() {
        // arg(1 + i) = (pi)/4
        Complex z = new Complex(1, 1);
        assertEquals(Math.PI / 4, z.arg(), TOL);

        // arg(i) = (pi)/2
        assertEquals(Math.PI / 2, Complex.I.arg(), TOL);

        // arg(-1) = (pi)
        assertEquals(Math.PI, new Complex(-1, 0).arg(), TOL);
    }

    @Test
    void testConjugate() {
        Complex z = new Complex(3, 4);
        Complex c = z.conjugate();
        assertEquals(3, c.re(), TOL);
        assertEquals(-4, c.im(), TOL);
    }

    @Test
    void testAddComplex() {
        Complex z1 = new Complex(3, 4);
        Complex z2 = new Complex(1, 1);
        Complex result = z1.add(z2);

        assertEquals(4, result.re(), TOL);
        assertEquals(5, result.im(), TOL);
    }

    @Test
    void testAddDouble() {
        Complex z = new Complex(3, 4);
        Complex result = z.add(2);

        assertEquals(5, result.re(), TOL);
        assertEquals(4, result.im(), TOL);
    }

    @Test
    void testSubtractComplex() {
        Complex z1 = new Complex(3, 4);
        Complex z2 = new Complex(1, 1);
        Complex result = z1.subtract(z2);

        assertEquals(2, result.re(), TOL);
        assertEquals(3, result.im(), TOL);
    }

    @Test
    void testSubtractDouble() {
        Complex z = new Complex(3, 4);
        Complex result = z.subtract(2);

        assertEquals(1, result.re(), TOL);
        assertEquals(4, result.im(), TOL);
    }

    @Test
    void testMultiplyComplex() {
        Complex z1 = new Complex(3, 4);
        Complex z2 = new Complex(1, 1);
        Complex result = z1.multiply(z2);

        // (3 + 4i)(1 + i) = (3 - 4) + (3 + 4)i = -1 + 7i
        assertEquals(-1, result.re(), TOL);
        assertEquals(7, result.im(), TOL);
    }

    @Test
    void testMultiplyDouble() {
        Complex z = new Complex(3, 4);
        Complex result = z.multiply(2);

        assertEquals(6, result.re(), TOL);
        assertEquals(8, result.im(), TOL);
    }

    @Test
    void testReciprocal() {
        Complex z = new Complex(3, 4);
        Complex r = z.reciprocal();

        // Reciprocal of 3+4i = (3/25) - (4/25)i
        assertEquals(3.0 / 25.0, r.re(), TOL);
        assertEquals(-4.0 / 25.0, r.im(), TOL);
    }

    @Test
    void testReciprocalZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Complex.ZERO.reciprocal();
        });
    }

    @Test
    void testDivideComplex() {
        Complex z1 = new Complex(3, 4);
        Complex z2 = new Complex(1, 1);
        Complex result = z1.divide(z2);

        // (3 + 4i) / (1 + 1i) = 3.5 + 0.5i
        assertEquals(3.5, result.re(), TOL);
        assertEquals(0.5, result.im(), TOL);
    }

    @Test
    void testDivideZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Complex.ONE.divide(Complex.ZERO);
        });
    }

    @Test
    void testDivideDouble() {
        Complex z = new Complex(3, 4);
        Complex result = z.divide(2);

        assertEquals(1.5, result.re(), TOL);
        assertEquals(4, result.im(), TOL);
    }

    @Test
    void testSqrt() {
        Complex z = new Complex(3, 4);
        Complex s = z.sqrt();

        // sqrt(3 + 4i) = 2 + i
        assertEquals(2, s.re(), TOL);
        assertEquals(1, s.im(), TOL);
    }

    @Test
    void testExp() {
        Complex z = new Complex(1, Math.PI);
        Complex e = z.exp();

        // e^(1 + (pi)i) = e * (-1) = -e
        assertEquals(-Math.exp(1), e.re(), TOL);
        assertEquals(0.0, e.im(), TOL);
    }

    @Test
    void testLog() {
        Complex z = new Complex(3, 4);
        Complex l = z.log();

        assertEquals(Math.log(5), l.re(), TOL);
        assertEquals(Math.atan2(4, 3), l.im(), TOL);
    }

    @Test
    void testExpLogIdentity() {
        Complex z = new Complex(3, 4);

        // exp(log(z)) = z
        Complex result = z.log().exp();
        assertEquals(z.re(), result.re(), TOL);
        assertEquals(z.im(), result.im(), TOL);
    }

    @Test
    void testToString() {
        assertEquals("3.0 + 4.0i", new Complex(3, 4).toString());
        assertEquals("3.0", new Complex(3, 0).toString());
        assertEquals("4.0i", new Complex(0, 4).toString());
        assertEquals("3.0 - 4.0i", new Complex(3, -4).toString());
    }
}
