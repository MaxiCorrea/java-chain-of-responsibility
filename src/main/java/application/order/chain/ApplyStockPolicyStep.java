package application.order.chain;

import domain.order.Order;
import domain.order.OrderPolicy;

public class ApplyStockPolicyStep extends AbstractOrderStep {

	private final OrderPolicy policy;
	
	public ApplyStockPolicyStep(
			final OrderPolicy policy) {
		this.policy = policy;
	}
	
	@Override
	public void perform(
			final Order order) {
		policy.apply(order);
	}

}
