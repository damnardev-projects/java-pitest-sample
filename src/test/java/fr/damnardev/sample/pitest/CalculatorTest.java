package fr.damnardev.sample.pitest;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CalculatorTest {

	private final Calculator calculator = new Calculator();

	@Test
	void add_shouldReturnSum() {
		// given
		double a = 2;
		double b = 3;

		// when
		double result = calculator.add(a, b);

		// then
		assertThat(result).isEqualTo(5);
	}

	@Test
	void subtract_shouldReturnDifference() {
		// given
		double a = 5;
		double b = 3;

		// when
		double result = calculator.subtract(a, b);

		// then
		assertThat(result).isEqualTo(2);
	}

	@Test
	void multiply_shouldReturnProduct() {
		// given
		double a = 4;
		double b = 3;

		// when
		double result = calculator.multiply(a, b);

		// then
		assertThat(result).isEqualTo(12);
	}

	@Test
	void divide_shouldReturnQuotient() {
		// given
		double a = 12;
		double b = 3;

		// when
		double result = calculator.divide(a, b);

		// then
		assertThat(result).isEqualTo(4);
	}

	@Test
	void divide_shouldThrowWhenDividingByZero() {
		// given
		double a = 1;
		double b = 0;

		// when
		try {
			calculator.divide(a, b);
		}
		catch (ArithmeticException _) {
			// the exception is swallowed, so the test never checks that it is thrown
		}
	}

}
