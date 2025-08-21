package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class CalculatorTests {
    Calculator calculator = new Calculator();

    @Test
    @DisplayName("Given that I want to add two values when informed by parameter the values 2 and 2 then it should return 4  ")
    void addition(){
        int result = calculator.addition(2, 2);
        assertEquals(4, result);
    }

    @Test
    @DisplayName("Given that I want to add two values when informed by parameter the values 10 and 5 it should return 15")
    void additionOfTenAndFiveShouldReturnFifteen() {
        int result = calculator.addition(10, 5);
        assertEquals(15, result);
    }

    @Test
    @DisplayName("Given that I want to add two values when informed by parameter the values -10 and 5 it should return -5")
    void additionWithNegativeValuesShouldWork() {
        int result = calculator.addition(-10, 5);
        assertEquals(-5, result);
    }

    @Test
    @DisplayName("Given that I want to add two values when informed by parameter the values 0 and 5 it should return 5")
    void additionWithZeroShouldReturnTheSameNumber() {
        int result = calculator.addition(0, 5);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("Given two number 2 and 3, when added in any order, then the result should be the same (commutativity)")
    void additionShouldBeCommutative() {
        assertEquals(calculator.addition(2,3) , calculator.addition(3, 2));
    }

    @Test
    @DisplayName("Given that I want to subtract the value, when informed by parameter the values 3 and 1 then it should return 2  ")
    void subtraction(){
        int result = calculator.subtraction(3, 1);

        assertEquals( 2, result);
    }

    @Test
    @DisplayName("Given that I want to subtract the value,when informed by parameter the values 8 and 2 it should return 6")
    void subtractionOfEightAndTwoShouldReturnSix() {
        int result = calculator.subtraction(8, 2);
        assertEquals(6, result);
    }


    @Test
    @DisplayName("Given that I want to subtract the value, when informed by parameter the values -10 and 5 it should return -15")
    void subtractionWithNegativeValuesShouldWork() {
        int result = calculator.subtraction(-10, 5);
        assertEquals(-15, result);
    }

    @Test
    @DisplayName("Given that I want to subtract the value, when informed by parameter the values 0 and 5 it should return -5")
    void subtractionWithZeroShouldReturnTheSameNumber() {
        int result = calculator.subtraction(0, 5);
        assertEquals(-5, result);
    }


    @Test
    @DisplayName("Given two numbers 2 and 3, when subtracted, then the result should not be commutative")
    void subtractionShouldNotBeCommutative() {
        // Given
        int a = 2;
        int b = 3;

        // When
        int result1 = calculator.subtraction(a, b); // 2 - 3
        int result2 = calculator.subtraction(b, a); // 3 - 2

        // Then
        assertNotEquals(result1, result2, "Subtraction should not be commutative");
    }



}
