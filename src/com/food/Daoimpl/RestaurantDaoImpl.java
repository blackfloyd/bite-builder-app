package com.food.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.RestaurantDao;
import com.food.model.Restaurant;
import com.food.model.User;
import com.food.utility.DBConnection;

public class RestaurantDaoImpl implements RestaurantDao {
	
	public static void main(String[] args) {
		

	}
	@Override
	public void addRestaurant(Restaurant restaurant) {
		String query="INSERT into restaurant(name,cuisineType,deliveryTime,address,adminUserId,rating,isActive)VALUES(?,?,?,?,?,?,?)";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			
			preparedStatement.setString(1, restaurant.getName());
			preparedStatement.setString(2, restaurant.getCuisineType());
			preparedStatement.setInt(3, restaurant.getDeliveryTime());
			preparedStatement.setString(4, restaurant.getAddress());
			preparedStatement.setInt(5, restaurant.getAdminUserId());
			preparedStatement.setFloat(6, restaurant.getRating());
			preparedStatement.setBoolean(7, restaurant.isActive());
			preparedStatement.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public Restaurant getRestaurant(int restaurantId) {
		String query="SELECT * from restaurant WHERE restaurantId=?";
		Restaurant restaurant=null;
		try (	Connection connection=DBConnection.getConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(query);){
			
			preparedStatement.setInt(1, restaurantId);
			try(ResultSet resultSet=preparedStatement.executeQuery();){
				if(resultSet.next()) {
					restaurant=new Restaurant(resultSet.getInt("restaurantId"),
							resultSet.getString("name"),
							resultSet.getString("cuisineType"),
							resultSet.getInt("deliveryTime"),
							resultSet.getString("address"),
							resultSet.getInt("adminUserId"),
							resultSet.getFloat("rating"),
							resultSet.getBoolean("isActive")
							);
				}
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return restaurant;
	}
			
	@Override
	public void updateRestaurant(Restaurant restaurant) {
		String query="UPDATE restaurant SET name=?,cuisineType=?,deliveryTime=?,address=?,adminUserId=?,Rating=?,isActive=? WHERE restaurantId=?";
		try(Connection connection=DBConnection.getConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(query);) {
				
				preparedStatement.setString(1, restaurant.getName());
				preparedStatement.setString(2,restaurant.getCuisineType());
				preparedStatement.setInt(3,restaurant.getDeliveryTime());
				preparedStatement.setString(4, restaurant.getAddress());
				preparedStatement.setInt(5, restaurant.getAdminUserId());
				preparedStatement.setFloat(6,restaurant.getRating());
				preparedStatement.setBoolean(7,restaurant.isActive());
				
				preparedStatement.setInt(8, restaurant.getRestaurantId());
				preparedStatement.executeUpdate();
			}catch(SQLException e){
				e.printStackTrace();
			}
		
		
	}
	@Override
	public void deleteRestaurant(int restaurantId) {
		String query="DELETE  from restaurant where restaurantId=? ";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1, restaurantId);
			preparedStatement.executeUpdate();
		}catch(SQLException e){
			e.printStackTrace();
		}
		
	}
	@Override
	public List<Restaurant> getAllRestaurants() {
		Restaurant restaurant=new Restaurant();
		List<Restaurant>restaurants=new ArrayList<Restaurant>(); 
		String query="SELECT * from restaurant";
		Connection connection=DBConnection.getConnection();
		try {
			Statement statement=connection.createStatement();
			ResultSet resultSet=statement.executeQuery(query);
			while(resultSet.next()) {
				restaurant=new Restaurant(resultSet.getInt("restaurantId"),
						resultSet.getString("name"),
						resultSet.getString("cuisineType"),
						resultSet.getInt("deliveryTime"),
						resultSet.getString("address"),
						resultSet.getInt("adminUserId"),
						resultSet.getFloat("rating"),
						resultSet.getBoolean("isActive")
						);
				restaurants.add(restaurant);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurants;
	}
	
}

