package application.order.chain;

import domain.order.Order;

public class ApplyConfirmStep extends AbstractOrderStep {

	@Override
	public void perform(
			final Order order) {
		order.confirm();
	}

}
