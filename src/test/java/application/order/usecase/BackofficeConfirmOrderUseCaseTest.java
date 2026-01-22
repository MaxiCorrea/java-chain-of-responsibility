package application.order.usecase;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import domain.order.Order;
import domain.order.OrderStatus;

class BackofficeConfirmOrderUseCaseTest {

	@Test
	void shouldConfirmVipOrder() {
		Order order = new Order(OrderStatus.PENDING, false, true, true);
		BackofficeConfirmOrderUseCase usecase = new BackofficeConfirmOrderUseCase();
		usecase.execute(order);
		assertEquals(OrderStatus.CONFIRMED, order.getStatus());
	}

}
