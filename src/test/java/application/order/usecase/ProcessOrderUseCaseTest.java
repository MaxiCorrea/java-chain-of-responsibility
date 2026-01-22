package application.order.usecase;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import domain.order.BusinessException;
import domain.order.Order;
import domain.order.OrderStatus;

class ProcessOrderUseCaseTest {

	@Test
	void shouldConfirmVipOrder() {
		Order order = new Order(OrderStatus.PENDING, true, false, true);
		ProcessOrderUseCase usecase = new ProcessOrderUseCase();
		usecase.execute(order);
		assertEquals(OrderStatus.CONFIRMED, order.getStatus());
		assertEquals(0.10, order.getDiscount());
	}

	@Test
	void shouldFailOnFraudPolicy() {
		Order order = new Order(OrderStatus.PENDING, true, true, true);
		ProcessOrderUseCase usecase = new ProcessOrderUseCase();
		assertThrows(BusinessException.class, () -> {
			usecase.execute(order);
		});
	}
	
}
