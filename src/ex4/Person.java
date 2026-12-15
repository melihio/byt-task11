package ex4;

public class Person {
	private final String last;
	private final String first;
	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getLast() {
		return last;
	}

	public String getFirst() {
		return first;
	}

	public String getMiddle() {
		return middle;
	}

	public String formatFullName() {
		return first + " " + (middle != null ? middle + " " : "") + last;
	}

	public String formatLastFirst() {
		return last + ", " + first + (middle != null ? " " + middle : "");
	}

	@Override
	public String toString() {
		return formatLastFirst();
	}
}
