package application.order.usecase;

import application.order.chain.ApplyConfirmStep;
import application.order.chain.ApplyVipDiscountStep;
import application.order.chain.OrderStep;
import domain.order.Order;
import domain.order.VipDiscountPolicy;

public class BackofficeConfirmOrderUseCase {

	private final OrderStep chain;
	
	public BackofficeConfirmOrderUseCase() {
		OrderStep vip = new ApplyVipDiscountStep(new VipDiscountPolicy());
		OrderStep confirm = new ApplyConfirmStep();
		vip.next(confirm);
		chain = confirm;
	}
	
	public void execute(
			final Order order) {
		chain.execute(order);
	}
	
}
