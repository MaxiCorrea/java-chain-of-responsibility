package application.order.chain;

import domain.order.Order;
import domain.order.OrderPolicy;

public class ApplyFraudPolicyStep extends AbstractOrderStep {

	private final OrderPolicy policy;
	
	public ApplyFraudPolicyStep(
			final OrderPolicy policy) {
		this.policy = policy;
	}
	
	@Override
	public void perform(
			final Order order) {
		policy.apply(order);
	}

}
