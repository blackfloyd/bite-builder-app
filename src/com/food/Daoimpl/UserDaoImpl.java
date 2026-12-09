package com.food.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.UserDao;
import com.food.model.User;
import com.food.utility.DBConnection;

public class UserDaoImpl implements UserDao{

	public static void main(String[] args) {
		

	}

	@Override
	public void addUser(User user) {
		String query="INSERT INTO user (userName,email,password,address,phoneNumber,createdDate,lastLoginDate) VALUES(?,?,?,?,?,?,?)";
		
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);) {
			
			preparedStatement.setString(1, user.getUserName());
			preparedStatement.setString(2,user.getEmail());
			preparedStatement.setString(3,user.getPassword());
			preparedStatement.setString(4, user.getAddress());
			preparedStatement.setLong(5,user.getPhoneNumber());
			preparedStatement.setTimestamp(6,new Timestamp(System.currentTimeMillis()));
			preparedStatement.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			preparedStatement.executeUpdate();
		}catch(SQLException e){
			e.printStackTrace();
		}
		
		
		
	}

	@Override
	public User getUser(int userId) {
		String query="SELECT * from user WHERE userId=?";
		User user=null;
		try (	Connection connection=DBConnection.getConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(query);){
			
			preparedStatement.setInt(1, userId);
			try(ResultSet resultSet=preparedStatement.executeQuery();){
				if(resultSet.next()) {
					user=new User(resultSet.getInt("userId"),
							resultSet.getString("userName"),
							resultSet.getString("email"),
							resultSet.getString("password"),
							resultSet.getString("address"),
							resultSet.getLong("phoneNumber"),
							resultSet.getTimestamp("createdDate"),
							resultSet.getTimestamp("lastLoginDate")
							);
				}
				
				
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user;
	}

	@Override
	public void updateUser(User user) {
		String query="UPDATE user SET username=?,email=?,password=?,address=?,phoneNumber=? WHERE userId=?";
		try(Connection connection=DBConnection.getConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(query);) {
				
				preparedStatement.setString(1, user.getUserName());
				preparedStatement.setString(2,user.getEmail());
				preparedStatement.setString(3,user.getPassword());
				preparedStatement.setString(4, user.getAddress());
				preparedStatement.setLong(5,user.getPhoneNumber());
				preparedStatement.setInt(6, user.getUserId());
				preparedStatement.executeUpdate();
			}catch(SQLException e){
				e.printStackTrace();
			}
		
	}

	@Override
	public void deleteUser(int userId) {
		String query="DELETE  from user where userId=? ";
		try(Connection connection=DBConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(query);){
			preparedStatement.setInt(1, userId);
			preparedStatement.executeUpdate();
		}catch(SQLException e){
			e.printStackTrace();
		}
		
	}

	@Override
	public List<User> getAllUsers() {
		User user=new User();
		List<User>users=new ArrayList<User>(); 
		String query="SELECT * from user";
		Connection connection=DBConnection.getConnection();
		try {
			Statement statement=connection.createStatement();
			ResultSet resultSet=statement.executeQuery(query);
			while(resultSet.next()) {
				user=new User(resultSet.getInt("userId"),
						resultSet.getString("userName"),
						resultSet.getString("email"),
						resultSet.getString("password"),
						resultSet.getString("address"),
						resultSet.getLong("phoneNumber"),
						resultSet.getTimestamp("createdDate"),
						resultSet.getTimestamp("lastLoginDate")
						);
				users.add(user);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return users;
	}

}
