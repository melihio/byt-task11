package ex3;

public class SubtractionExpression extends BinaryExpression {
	public SubtractionExpression(Expression left, Expression right) {
		super(left, right);
	}

	@Override
	public int evaluate() {
		return left.evaluate() - right.evaluate();
	}
}
