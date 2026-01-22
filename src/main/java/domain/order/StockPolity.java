package domain.order;

public class StockPolity implements OrderPolicy {

	@Override
	public void apply(
			final Order order) {
		if(!order.hasStock()) 
			throw new BusinessException("Order without stock");
	}

}
