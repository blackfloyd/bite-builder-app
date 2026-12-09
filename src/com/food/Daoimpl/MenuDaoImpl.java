package com.food.Daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.food.dao.MenuDao;
import com.food.model.Menu;
import com.food.utility.DBConnection;

public class MenuDaoImpl implements MenuDao {

	public static void main(String[] args) {

	}

	@Override
	public void addMenu(Menu menu) {
		String query = "INSERT into `menu` (restaurantId,itemName,description,price,isAvailable,category,createdAt,updatedAt,deletedAt)VALUES(?,?,?,?,?,?,?,?,?)";
		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query);) {

			preparedStatement.setInt(1, menu.getRestaurantId());
			preparedStatement.setString(2, menu.getItemName());
			preparedStatement.setString(3, menu.getDescription());
			preparedStatement.setFloat(4, menu.getPrice());
			preparedStatement.setBoolean(5, menu.isAvailable());
			preparedStatement.setString(6, menu.getCategory());
			preparedStatement.setTimestamp(7, menu.getCreatedAt() != null ? Timestamp.valueOf(menu.getCreatedAt()) : null);
			preparedStatement.setTimestamp(8, menu.getUpdatedAt() != null ? Timestamp.valueOf(menu.getUpdatedAt()) : null);
			preparedStatement.setTimestamp(9, menu.getDeletedAt() != null ? Timestamp.valueOf(menu.getDeletedAt()) : null);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public Menu getMenu(int menuId) {
		Menu menu = null;
		String query = "SELECT * from `menu` where menuId=?";
		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query);) {

			preparedStatement.setInt(1, menuId);
			try (ResultSet resultSet = preparedStatement.executeQuery();) {
				if (resultSet.next()) {
					menu = new Menu(resultSet.getInt("menuId"),
							resultSet.getInt("restaurantId"),
							resultSet.getString("itemName"),
							resultSet.getString("description"),
							resultSet.getFloat("price"),
							resultSet.getBoolean("isAvailable"),
							resultSet.getString("category"),
							resultSet.getTimestamp("createdAt") != null ? resultSet.getTimestamp("createdAt").toLocalDateTime() : null,
							resultSet.getTimestamp("updatedAt") != null ? resultSet.getTimestamp("updatedAt").toLocalDateTime() : null,
							resultSet.getTimestamp("deletedAt") != null ? resultSet.getTimestamp("deletedAt").toLocalDateTime() : null);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menu;
	}

	@Override
	public void updatemenu(Menu menu) {
		String query = "UPDATE `menu` set restaurantId=?,itemName=?,description=?,price=?,isAvailable=?,category=?,createdAt=?,updatedAt=?,deletedAt=? where menuId=?";
		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query);) {

			preparedStatement.setInt(1, menu.getRestaurantId());
			preparedStatement.setString(2, menu.getItemName());
			preparedStatement.setString(3, menu.getDescription());
			preparedStatement.setFloat(4, menu.getPrice());
			preparedStatement.setBoolean(5, menu.isAvailable());
			preparedStatement.setString(6, menu.getCategory());
			preparedStatement.setTimestamp(7, menu.getCreatedAt() != null ? Timestamp.valueOf(menu.getCreatedAt()) : null);
			preparedStatement.setTimestamp(8, menu.getUpdatedAt() != null ? Timestamp.valueOf(menu.getUpdatedAt()) : null);
			preparedStatement.setTimestamp(9, menu.getDeletedAt() != null ? Timestamp.valueOf(menu.getDeletedAt()) : null);

			preparedStatement.setInt(10, menu.getMenuId());

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteMenu(int menuId) {
		String query = "DELETE from `menu` where menuId=?";
		try (Connection connection = DBConnection.getConnection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query);) {

			preparedStatement.setInt(1, menuId);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Menu> getAllMenu() {
		Menu menu = null;
		List<Menu> menuList = new ArrayList<Menu>();
		String query = "SELECT * from `menu`";
		try (Connection connection = DBConnection.getConnection();
			 Statement statement = connection.createStatement();
			 ResultSet resultSet = statement.executeQuery(query);) {
			while (resultSet.next()) {
				menu = new Menu(resultSet.getInt("menuId"),
						resultSet.getInt("restaurantId"),
						resultSet.getString("itemName"),
						resultSet.getString("description"),
						resultSet.getFloat("price"),
						resultSet.getBoolean("isAvailable"),
						resultSet.getString("category"),
						resultSet.getTimestamp("createdAt") != null ? resultSet.getTimestamp("createdAt").toLocalDateTime() : null,
						resultSet.getTimestamp("updatedAt") != null ? resultSet.getTimestamp("updatedAt").toLocalDateTime() : null,
						resultSet.getTimestamp("deletedAt") != null ? resultSet.getTimestamp("deletedAt").toLocalDateTime() : null);
				menuList.add(menu);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return menuList;
	}

}