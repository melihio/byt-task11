package ex1;

public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (actual.length != expected.length) {
			return false;
		}
		return entriesMatch(expected, actual, clipLimit, delta);
	}

	private boolean entriesMatch(int[] expected, int[] actual, int clipLimit, int delta) {
		for (int i = 0; i < actual.length; i++) {
			int clipped = Math.min(actual[i], clipLimit);
			if (Math.abs(expected[i] - clipped) > delta) {
				return false;
			}
		}
		return true;
	}
}
