package domain.order;

public class StockPolicy implements OrderPolicy {

	@Override
	public void apply(
			final Order order) {
		if(!order.hasStock()) 
			throw new BusinessException("Order without stock");
	}

}
