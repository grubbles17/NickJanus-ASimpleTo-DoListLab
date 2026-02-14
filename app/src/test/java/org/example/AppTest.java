package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AppTest {
  // Put your tests here!
	
	@Test 
	void oneSelectedAsksForTask() {
		var app = new App();
		assertTrue(calculator.add(0, 1) == 1);
	}
	
	@Test
	void twoSelectedAsksForTaskList() {
		var app = new App();
		assertTrue(calculator.add(1, 1) == 2);
	}
	
	@Test
	void checkSelectedNumberFalse() {
		var app = new App();
		asssertFalse(pick < 0 && pick > 4);
	}
}
