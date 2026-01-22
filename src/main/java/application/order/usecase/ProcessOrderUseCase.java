package application.order.usecase;

import application.order.chain.ApplyConfirmStep;
import application.order.chain.ApplyFraudPolicyStep;
import application.order.chain.ApplyStockPolicyStep;
import application.order.chain.ApplyVipDiscountStep;
import application.order.chain.OrderStep;
import domain.order.FraudPolicy;
import domain.order.Order;
import domain.order.StockPolicy;
import domain.order.VipDiscountPolicy;

public class ProcessOrderUseCase {

	private OrderStep chain;
	
	public ProcessOrderUseCase() {
		OrderStep stock = new ApplyStockPolicyStep(new StockPolicy());
		OrderStep fraud = new ApplyFraudPolicyStep(new FraudPolicy());
		OrderStep vip = new ApplyVipDiscountStep(new VipDiscountPolicy());
		OrderStep confirm = new ApplyConfirmStep();
		
		stock.next(fraud);
		fraud.next(vip);
		vip.next(confirm);
		
		this.chain = stock;
	}
	
	public void execute(
			final Order order) {
		chain.execute(order);
	}
	
}
