package domain.order;

public class Order {

	private OrderStatus status;
	private double discount;
	private boolean hasStock;
	private boolean isFraud;
	private boolean isVip;
	
	public Order(
			final OrderStatus status,
			final boolean hasStock,
			final boolean isFraud,
			final boolean isVip) {
		this.status = status;
		this.hasStock = hasStock;
		this.isFraud = isFraud;
		this.isVip = isVip;
		this.discount = 0.0;
	}
	
	public boolean hasStock() {
		return hasStock;
	}

	public boolean isFraudulent() {
		return isFraud;
	}

	public boolean isVipCustomer() {
		return isVip;
	}
	
	public void applyDiscount(
			final double discount) {
		this.discount = discount;
	}

	public void confirm() {
		if(status == OrderStatus.CONFIRMED)
			throw new BusinessException("Order already confirmed");
		this.status = OrderStatus.CONFIRMED;
	}
	
	public OrderStatus getStatus() {
		return status;
	}
	
	public double getDiscount() {
		return discount;
	}

}
