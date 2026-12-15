package ex3;

public class ConstantExpression implements Expression {
	private final int value;

	public ConstantExpression(int value) {
		this.value = value;
	}

	@Override
	public int evaluate() {
		return value;
	}
}
