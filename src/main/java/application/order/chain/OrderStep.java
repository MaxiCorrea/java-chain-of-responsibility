package application.order.chain;

import domain.order.Order;

public interface OrderStep {

	void execute(Order order);
	
	void next(OrderStep step);
	
}
