package javaFeatures;

public class This_Super_KeywordsUsage extends ClassC {
	int a;

	public This_Super_KeywordsUsage(int a) {

		super(a);
		this.a = a;
	}

	public int increment() {
		a = a + 1;
		return a;
	}

}
