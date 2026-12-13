package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MathUtilsTest {

    @Test
    void factorialOfZeroIsOne() {
        assertEquals(1, MathUtils.factorial(0));
    }

    @Test
    void factorialOfFiveIs120() {
        assertEquals(120, MathUtils.factorial(5));
    }

    @Test
    void factorialOfNegativeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(-1));
    }

    @Test
    void factorialOfOneIsOne() {
        assertEquals(1, MathUtils.factorial(1));
    }

    @Test
    void factorialOfTwentyIsCorrect() {
        assertEquals(2432902008176640000L, MathUtils.factorial(20));
    }

    @Test
    void factorialOfTwentyOneThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(21));
    }

    @Test
    void triangleAreaOfBase6AndHeight4Is12() {
        assertEquals(12.0, MathUtils.triangleArea(6, 4), 0.0001);
    }

    @Test
    void triangleAreaGivesFractionalResult() {
        assertEquals(4.5, MathUtils.triangleArea(3, 3), 0.0001);
    }

    @Test
    void triangleAreaWithZeroBaseThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.triangleArea(0, 5));
    }

    @Test
    void triangleAreaWithNegativeHeightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.triangleArea(5, -2));
    }
    @Test
    void addTwoNumbers() {
        assertEquals(5, MathUtils.add(2, 3));
    }

    @Test
    void subtractTwoNumbers() {
        assertEquals(6, MathUtils.subtract(10, 4));
    }

    @Test
    void multiplyTwoNumbers() {
        assertEquals(12, MathUtils.multiply(3, 4));
    }

    @Test
    void multiplyByZeroGivesZero() {
        assertEquals(0, MathUtils.multiply(5, 0));
    }

    @Test
    void divideGivesFractionalResult() {
        assertEquals(3.5, MathUtils.divide(7, 2), 0.0001);
    }

    @Test
    void divideEvenlyGivesWholeNumber() {
        assertEquals(5.0, MathUtils.divide(10, 2), 0.0001);
    }

    @Test
    void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> MathUtils.divide(5, 0));
    }

    @Test
    void compareFirstGreaterReturnsOne() {
        assertEquals(1, MathUtils.compare(5, 3));
    }

    @Test
    void compareFirstSmallerReturnsMinusOne() {
        assertEquals(-1, MathUtils.compare(3, 5));
    }

    @Test
    void compareEqualNumbersReturnsZero() {
        assertEquals(0, MathUtils.compare(4, 4));
    }
}