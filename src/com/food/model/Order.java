package com.food.model;

import java.time.LocalDateTime;

public class Order {
		public enum OrderStatus{
			PLACED,CONFIRMED,PREPARING,OUT_FOR_DELIVERY,DELIVERED,CANCELLED
		}
		public enum PaymentMethod{
			COD,UPI,CARD,NET_BANKING
		}
	
	
	
		private int orderId;
		private int userId;
		private int restaurantId;
		private LocalDateTime orderDate;
		private float totalAmount;
		private OrderStatus orderStatus; 
		private PaymentMethod paymentMethod;
		
		
	public static void main(String[] args) {
		
		
	}
	
	public Order() {
	}
	
	public Order(int orderId, int userId, int restaurantId, LocalDateTime orderDate, float totalAmount,
			OrderStatus orderStatus, PaymentMethod paymentMethod) {
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.paymentMethod = paymentMethod;
	}
	
	

	public Order(int userId, int restaurantId, LocalDateTime orderDate, float totalAmount, OrderStatus orderStatus,
			PaymentMethod paymentMethod) {
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.paymentMethod = paymentMethod;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userid=" + userId + ", restaurantId=" + restaurantId + ", orderDate="
				+ orderDate + ", totalAmount=" + totalAmount + ", orderStatus=" + orderStatus + ", paymentMethod="
				+ paymentMethod + "]";
	}

	public int getOrderId() {
		return orderId;
	}


	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}


	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public int getRestaurantId() {
		return restaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public LocalDateTime getOrderDate() {
		return orderDate;
	}


	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}


	public float getTotalAmount() {
		return totalAmount;
	}


	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}


	public OrderStatus getOrderStatus() {
		return orderStatus;
	}


	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}


	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}


	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}


	

	

}
