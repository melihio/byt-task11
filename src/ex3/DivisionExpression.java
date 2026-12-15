package ex3;

public class DivisionExpression extends BinaryExpression {
	public DivisionExpression(Expression left, Expression right) {
		super(left, right);
	}

	@Override
	public int evaluate() {
		return left.evaluate() / right.evaluate();
	}
}
