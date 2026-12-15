package ex3;

public class AdditionExpression extends BinaryExpression {
	public AdditionExpression(Expression left, Expression right) {
		super(left, right);
	}

	@Override
	public int evaluate() {
		return left.evaluate() + right.evaluate();
	}
}
