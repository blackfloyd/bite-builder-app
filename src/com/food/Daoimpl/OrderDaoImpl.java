package com.food.Daoimpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.OrderDao;
import com.food.model.Order;
import com.food.utility.DBConnection;

public class OrderDaoImpl implements OrderDao {

	@Override
	public void addOrder(Order order) {
		String query="INSERT into `Order`(userId,restaurantId,orderDate,totalAmount,orderStatus,paymentMethod)VALUES(?,?,?,?,?,?)";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1,order.getUserId());
			preparedStatement.setInt(2,order.getRestaurantId());
			preparedStatement.setObject(3,order.getOrderDate());
			preparedStatement.setFloat(4,order.getTotalAmount());
			preparedStatement.setString(5,order.getOrderStatus().name());
			preparedStatement.setString(6,order.getPaymentMethod().name());
			
			preparedStatement.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Order getOrder(int orderId) {
		String query="SELECT * from `Order` where orderId=?";
		Order order=null;
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1, orderId);
			try(ResultSet resultSet=preparedStatement.executeQuery();){
				if(resultSet.next()) {
					LocalDateTime orderDate = resultSet.getObject("orderDate",LocalDateTime.class);

					Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(resultSet.getString("orderStatus"));
					Order.PaymentMethod paymentMethod = Order.PaymentMethod.valueOf(resultSet.getString("paymentMethod"));

					order=new Order(resultSet.getInt("orderId"),
							resultSet.getInt("userId"),
							resultSet.getInt("restaurantId"),
							orderDate,
							resultSet.getFloat("totalAmount"),
							orderStatus,
							paymentMethod);
				}
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return order;
	}

	@Override
	public void updateOrder(Order order) {
		String query="UPDATE `Order` SET userId=?,restaurantId=?,orderDate=?,totalAmount=?,orderStatus=?,paymentMethod=? WHERE orderId=?";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1, order.getUserId());
			preparedStatement.setInt(2,order.getRestaurantId());
			preparedStatement.setObject(3,order.getOrderDate());
			preparedStatement.setFloat(4, order.getTotalAmount());
			preparedStatement.setString(5, order.getOrderStatus().name());
			preparedStatement.setString(6,order.getPaymentMethod().name());
			
			preparedStatement.setInt(7, order.getOrderId());
			preparedStatement.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void deleteOrder(int orderId) {
		String query="DELETE from `order` where orderId=?";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
				preparedStatement.setInt(1, orderId);
				preparedStatement.executeUpdate();
			}catch(SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public List<Order> getAllOrders() {
		Order order=null;
		List<Order>orders=new ArrayList<Order>();
		String query="SELECT * from `order`";
		try(Connection connection=DBConnection.getConnection();
			Statement statement=connection.createStatement();
			ResultSet resultSet=statement.executeQuery(query);){
				while(resultSet.next()) {
					LocalDateTime orderDate=resultSet.getObject("orderDate",LocalDateTime.class);
					Order.OrderStatus orderStatus=Order.OrderStatus.valueOf(resultSet.getString("orderStatus"));
					Order.PaymentMethod paymentMethod=Order.PaymentMethod.valueOf(resultSet.getString("paymentmethod"));
					order=new Order(resultSet.getInt("orderId"),
							resultSet.getInt("userId"),
							resultSet.getInt("restaurantId"),
							orderDate,
							resultSet.getFloat("totalAmount"),
							orderStatus,
							paymentMethod);
					orders.add(order);
				}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return orders;
	}

}
