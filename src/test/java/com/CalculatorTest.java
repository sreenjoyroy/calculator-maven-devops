package com;


import org.junit.jupiter.api.Test;

import junit.framework.Assert;

public class CalculatorTest {

	@Test
	void testAddition() {
		Calculator calculator = new Calculator();
		int result = calculator.add(4, 3);
		Assert.assertEquals(7, result);
	}

}
