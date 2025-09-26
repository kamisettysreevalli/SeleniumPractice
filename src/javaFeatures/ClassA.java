package javaFeatures;

import org.testng.annotations.BeforeTest;

public class ClassA {
	public void Testq() {
		System.out.println("I'm ready to learn");
	}

	@BeforeTest
	public void beforetesta() {
		System.out.println("Run before");
	}
}
