package ex3;

public class MultiplicationExpression extends BinaryExpression {
	public MultiplicationExpression(Expression left, Expression right) {
		super(left, right);
	}

	@Override
	public int evaluate() {
		return left.evaluate() * right.evaluate();
	}
}
