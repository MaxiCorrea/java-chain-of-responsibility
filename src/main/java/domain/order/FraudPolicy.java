package domain.order;

public class FraudPolicy implements OrderPolicy {

	@Override
	public void apply(
			final Order order) {
		if(order.isFraudulent())
			throw new BusinessException("Fraud detected");
	}

}
