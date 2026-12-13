package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class MathUtilsTest {

    @Test
    public void factorialOfZeroIsOne() {
        assertEquals(MathUtils.factorial(0), 1);
    }

    @Test
    public void factorialOfFiveIs120() {
        assertEquals(MathUtils.factorial(5), 120);
    }

    @Test
    public void factorialOfNegativeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(-1));
    }

    @Test
    public void factorialOfOneIsOne() {
        assertEquals(MathUtils.factorial(1), 1);
    }

    @Test
    public void factorialOfTwentyIsCorrect() {
        assertEquals(MathUtils.factorial(20), 2432902008176640000L);
    }

    @Test
    public void factorialOfTwentyOneThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(21));
    }

    @Test
    public void triangleAreaOfBase6AndHeight4Is12() {
        assertEquals(MathUtils.triangleArea(6, 4), 12.0, 0.0001);
    }

    @Test
    public void triangleAreaGivesFractionalResult() {
        assertEquals(MathUtils.triangleArea(3, 3), 4.5, 0.0001);
    }

    @Test
    public void triangleAreaWithZeroBaseThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.triangleArea(0, 5));
    }

    @Test
    public void triangleAreaWithNegativeHeightThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.triangleArea(5, -2));
    }

    @Test
    public void addTwoNumbers() {
        assertEquals(MathUtils.add(2, 3), 5);
    }

    @Test
    public void subtractTwoNumbers() {
        assertEquals(MathUtils.subtract(10, 4), 6);
    }

    @Test
    public void multiplyTwoNumbers() {
        assertEquals(MathUtils.multiply(3, 4), 12);
    }

    @Test
    public void multiplyByZeroGivesZero() {
        assertEquals(MathUtils.multiply(5, 0), 0);
    }

    @Test
    public void divideGivesFractionalResult() {
        assertEquals(MathUtils.divide(7, 2), 3.5, 0.0001);
    }

    @Test
    public void divideEvenlyGivesWholeNumber() {
        assertEquals(MathUtils.divide(10, 2), 5.0, 0.0001);
    }

    @Test
    public void divideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> MathUtils.divide(5, 0));
    }

    @Test
    public void compareFirstGreaterReturnsOne() {
        assertEquals(MathUtils.compare(5, 3), 1);
    }

    @Test
    public void compareFirstSmallerReturnsMinusOne() {
        assertEquals(MathUtils.compare(3, 5), -1);
    }

    @Test
    public void compareEqualNumbersReturnsZero() {
        assertEquals(MathUtils.compare(4, 4), 0);
    }
}