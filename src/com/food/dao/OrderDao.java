package com.food.dao;

import java.util.List;

import com.food.model.Order;

public interface OrderDao {
	void addOrder(Order order);
	Order getOrder(int orderId);
	void updateOrder(Order orderr);
	void deleteOrder(int orderId);
	List<Order> getAllOrders();
}
