package cg.demo.Assessment1;

import java.util.List;

import cg.demo.Assessment1.entities.Order;

public interface iOrderDao {
	
	public boolean addOrder(Order order, int custId);
	public Order getOrder(int orderId);
	public List<Order> getOrders(String custName);
}
