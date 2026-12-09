package com.food.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.OrderItemDao;
import com.food.model.OrderItem;
import com.food.utility.DBConnection;

public class OrderItemDaoImpl implements OrderItemDao {

	public static void main(String[] args) {
		

	}

	@Override
	public void addOrderItem(OrderItem orderItem) {
		String query="INSERT into `OrderItem` (orderId,menuId,quantity,itemTotal)VALUES(?,?,?,?)";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
				
			preparedStatement.setInt(1, orderItem.getOrderId());
			preparedStatement.setInt(2,orderItem.getMenuId());
			preparedStatement.setInt(3,orderItem.getQuantity());
			preparedStatement.setFloat(4, orderItem.getItemTotal());
			preparedStatement.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public OrderItem getOrderItem(int orderItemId) {
		OrderItem orderItem=null;
		String query="SELECT * from `OrderItem` where orderItemId=?";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			
			preparedStatement.setInt(1, orderItemId);
			try(ResultSet resultSet=preparedStatement.executeQuery();){
				if(resultSet.next()) {
					orderItem= new OrderItem(resultSet.getInt("orderItemId"),
							resultSet.getInt("orderId"),
							resultSet.getInt("menuId"),
							resultSet.getInt("quantity"),
							resultSet.getFloat("itemTotal"));
				}
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return orderItem;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {
		String query="UPDATE `OrderItem` set orderId=?,menuId=?,quantity=?,itemTotal=? where orderItemId=?";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			
			preparedStatement.setInt(1, orderItem.getOrderId());
			preparedStatement.setInt(2, orderItem.getMenuId());
			preparedStatement.setInt(3, orderItem.getQuantity());
			preparedStatement.setFloat(4, orderItem.getItemTotal());
			
			preparedStatement.setInt(5, orderItem.getOrderItemId());
			
			preparedStatement.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrderItem(int orderItemId) {
		String query="DELETE from  `OrderItem` where orderItemId=?";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1,orderItemId);
			preparedStatement.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<OrderItem> getAllOrderItems() {
		OrderItem orderItem=null;
		List<OrderItem>orderItems=new ArrayList<OrderItem>();
		String query="SELECT * from `orderItem`";
		try(Connection connection=DBConnection.getConnection();
			Statement statement=connection.createStatement();
			ResultSet resultSet=statement.executeQuery(query);){
				while(resultSet.next()) {
					orderItem=new OrderItem(resultSet.getInt("orderItemId"),
							resultSet.getInt("orderId"),
							resultSet.getInt("menuId"),
							resultSet.getInt("quantity"),
							resultSet.getFloat("itemTotal"));
					orderItems.add(orderItem);
				}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
				
		return orderItems;
	}

}
