package domain.order;

public class VipDiscountPolicy implements OrderPolicy {

	@Override
	public void apply(
			final Order order) {
		if(order.isVipCustomer())
			order.applyDiscount(0.10);
	}

}
