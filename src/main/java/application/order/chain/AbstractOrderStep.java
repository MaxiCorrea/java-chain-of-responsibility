package application.order.chain;

import domain.order.Order;

public abstract class AbstractOrderStep implements OrderStep {

	private OrderStep next;
	
	@Override
	public void next(
			final OrderStep step) {
		this.next = step;
	}
	
	@Override
	public void execute(
			final Order order) {
		perform(order);
		if(next != null)
			next.execute(order);
	}


	public abstract void perform(Order order);

}
