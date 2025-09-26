package javaFeatures;

import org.testng.annotations.Test;

public class ClassB extends ClassA {
	@Test
	public void testRun() {
		int a = 2;
		Testq();
		This_Super_KeywordsUsage tku = new This_Super_KeywordsUsage(a);
		System.out.println(tku.increment());
		System.out.println(tku.multiplytwo());

	}

}
