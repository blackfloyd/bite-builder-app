package com.food.dao;

import java.util.List;

import com.food.model.Menu;

public interface MenuDao {
	void addMenu(Menu menu);
	Menu getMenu(int menuId);
	void updatemenu(Menu menu);
	void deleteMenu(int menuId);
	List<Menu>getAllMenu();
}
