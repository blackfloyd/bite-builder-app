package com.food.utility;
import java.util.List;

import com.food.Daoimpl.MenuDaoImpl;
import com.food.Daoimpl.OrderDaoImpl;
import com.food.Daoimpl.OrderItemDaoImpl;
import com.food.Daoimpl.RestaurantDaoImpl;
import com.food.Daoimpl.UserDaoImpl;
import com.food.dao.MenuDao;
import com.food.dao.OrderItemDao;
import com.food.model.OrderItem;
public class test {
	public static void main(String[] args) {
		//System.out.println(DBConnection.getConnection());
		UserDaoImpl u=new UserDaoImpl();
//		User user=new User("Max","max@gmail.com","max@123","BTM1",7849953941L);
//		u.addUser(user);
//		System.out.println("User Added");
//		User fetchedUser=u.getUser(3);
//		if(fetchedUser!=null) {
//			System.out.println(fetchedUser);
//		}else {
//			System.out.println("User not found.");
//		}
//		List<User>allUsers=u.getAllUsers();
//		for(User user:allUsers) {
//			System.out.println(user);
//		}
//		User user=u.getUser(5);
//		user.setUserName("zayn");
//		user.setEmail("zayn@gmail.com");
//		user.setPassword("zayn@123");
//		user.setAddress("BTM2");
//		user.setPhoneNumber(75388829320L);
//		System.out.println("USER UPDATED");
//		u.deleteUser(5);
//		System.out.println("USER DELETED");
		RestaurantDaoImpl r=new RestaurantDaoImpl();
//		Restaurant restaurant=new Restaurant("FasterFries","Indian,Chinese",90,"PromisedNeverland",10,4.5f,true);
//		r.addRestaurant(restaurant);
//		System.out.println("RESTAURANT ADDED");
//		Restaurant fetchedRestaurant=r.getRestaurant(7);
//		if(fetchedRestaurant!=null) {
//			System.out.println(fetchedRestaurant);
//		}else {
//			System.out.println("Restaurant Not Found.");
//		}
//		Restaurant restaurant=r.getRestaurant(1);
//		restaurant.setName("FASTER FRIES EXPRESS");
//		restaurant.setCuisineType("Chinese");
//		restaurant.setDeliveryTime(45);
//		restaurant.setAddress("BTM 2ND STAGE ");
//		restaurant.setAdminUserId(7);
//		restaurant.setRating(4.8f);
//		restaurant.setActive(true);
//		System.out.println("RESTAURANT UPDATED");
//		r.deleteRestaurant(1);
//		System.out.println("RESTAURANT DELETED");
//		List<Restaurant>allRestaurants=r.getAllRestaurants();
//		for(Restaurant restaurant:allRestaurants) {
//			System.out.println(restaurant);
//		}
		OrderDaoImpl o=new OrderDaoImpl();
//		Order order=new Order(4,2,LocalDateTime.now(),450.50f,Order.OrderStatus.PREPARING,Order.PaymentMethod.UPI);
//		o.addOrder(order);
//		System.out.println("Order Placed");
//		o.addOrder(new Order(4, 2, LocalDateTime.now(), 450.50f, Order.OrderStatus.PREPARING, Order.PaymentMethod.UPI));
//		o.addOrder(new Order(3, 1, LocalDateTime.now().minusMinutes(15), 320.00f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.CARD));
//		o.addOrder(new Order(4, 3, LocalDateTime.now().minusHours(1), 780.75f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.COD));
//		o.addOrder(new Order(2, 2, LocalDateTime.now().minusHours(2), 199.00f, Order.OrderStatus.CANCELLED, Order.PaymentMethod.UPI));
//		o.addOrder(new Order(3, 4, LocalDateTime.now().minusDays(1), 610.25f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.CARD));
//		o.addOrder(new Order(1, 1, LocalDateTime.now().minusDays(1), 540.00f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.UPI));
//		o.addOrder(new Order(2, 3, LocalDateTime.now().minusDays(2), 890.50f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.COD));
//		o.addOrder(new Order(4, 1, LocalDateTime.now().minusDays(3), 275.00f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.UPI));
//		o.addOrder(new Order(1, 2, LocalDateTime.now().minusDays(4), 1120.00f, Order.OrderStatus.DELIVERED, Order.PaymentMethod.CARD));
//	
//
//		System.out.println(" Orders Placed");
//		Order fetchedOrder=o.getOrder(8);
//		if(fetchedOrder!=null) {
//			System.out.println(fetchedOrder);
//		}
//		Order order = o.getOrder(3);
//		if (order != null) {
//			order.setUserId(2);
//			o.updateOrder(order);
//			System.out.println("Order Updated");
//		} else {
//			System.out.println("Order Not Found");
//		}
//		o.deleteOrder(10);
//		System.out.println("ORDER DELETED");
//		
		MenuDao m = new MenuDaoImpl();

//		Menu menu = new Menu(2, "Paneer Butter Masala", "Rich creamy tomato gravy with soft paneer cubes", 280.00f, true, "Main Course", LocalDateTime.now(), LocalDateTime.now(), null);
//		m.addMenu(menu);
//		System.out.println("Menu Item Added");
//
//		m.addMenu(new Menu(2, "Butter Naan", "Soft tandoori flatbread brushed with butter", 45.00f, true, "Breads", LocalDateTime.now().minusMinutes(15), LocalDateTime.now(), null));
//		m.addMenu(new Menu(1, "Chicken Biryani", "Aromatic basmati rice cooked with spiced chicken", 340.00f, true, "Biryani", LocalDateTime.now().minusHours(1), LocalDateTime.now(), null));
//		m.addMenu(new Menu(3, "Margherita Pizza", "Classic mozzarella cheese and fresh basil pizza", 299.00f, true, "Pizza", LocalDateTime.now().minusHours(2), LocalDateTime.now(), null));
//		m.addMenu(new Menu(2, "Masala Dosa", "Crispy rice crepe stuffed with spiced potato filling", 120.00f, false, "South Indian", LocalDateTime.now().minusDays(1), LocalDateTime.now(), null));
//		m.addMenu(new Menu(4, "Veg Manchurian", "Crispy vegetable balls tossed in spicy soy garlic sauce", 210.00f, true, "Starters", LocalDateTime.now().minusDays(1), LocalDateTime.now(), null));
//		m.addMenu(new Menu(1, "Mutton Rogan Josh", "Slow-cooked tender mutton in Kashmiri spices", 420.00f, true, "Main Course", LocalDateTime.now().minusDays(2), LocalDateTime.now(), null));
//		m.addMenu(new Menu(3, "Garlic Breadsticks", "Baked breadsticks topped with garlic butter and herbs", 149.00f, true, "Sides", LocalDateTime.now().minusDays(3), LocalDateTime.now(), null));
//		m.addMenu(new Menu(2, "Gulab Jamun", "Deep-fried milk solids soaked in rose cardamom syrup", 90.00f, true, "Desserts", LocalDateTime.now().minusDays(4), LocalDateTime.now(), null));
//
//		System.out.println("Menu Items Added");

//		Menu fetchedMenu = m.getMenu(1);
//		if (fetchedMenu != null) {
//			System.out.println(fetchedMenu);
//		}

//		Menu menuToUpdate = m.getMenu(3);
//		if (menuToUpdate != null) {
//			menuToUpdate.setPrice(319.00f);
//			menuToUpdate.setUpdatedAt(LocalDateTime.now());
//			m.updatemenu(menuToUpdate);
//			System.out.println("Menu Updated");
//		} else {
//			System.out.println("Menu Not Found");
//		}
//
//		List<Menu> allMenus = m.getAllMenu();
//		for (Menu item : allMenus) {
//			System.out.println(item);
//		}
//
//		m.deleteMenu(9);
//		System.out.println("MENU DELETED");
//		
		OrderItemDao oi = new OrderItemDaoImpl();
//
//		OrderItem orderItem = new OrderItem(4, 5, 3, 360.00f);
//		oi.addOrderItem(orderItem);
//		System.out.println("ORDER ITEM ADDED");
//
//		oi.addOrderItem(new OrderItem(1, 1, 2, 560.00f));
//		oi.addOrderItem(new OrderItem(1, 2, 4, 180.00f));
//		oi.addOrderItem(new OrderItem(2, 4, 1, 299.00f));
//		oi.addOrderItem(new OrderItem(3, 6, 2, 420.00f));
//		oi.addOrderItem(new OrderItem(5, 8, 3, 447.00f));
//		oi.addOrderItem(new OrderItem(6, 1, 1, 280.00f));
//		oi.addOrderItem(new OrderItem(7, 4, 2, 598.00f));
//		oi.addOrderItem(new OrderItem(8, 2, 5, 225.00f));
//
//		System.out.println("Order Items Added");
//
//		OrderItem fetchedOrderItem = oi.getOrderItem(3);
//		if (fetchedOrderItem != null) {
//			System.out.println(fetchedOrderItem);
//		}

//		OrderItem itemToUpdate = oi.getOrderItem(2);
//		if (itemToUpdate != null) {
//			itemToUpdate.setQuantity(3);
//			itemToUpdate.setItemTotal(840.00f);
//			oi.updateOrderItem(itemToUpdate);
//			System.out.println("Order Item Updated");
//		} else {
//			System.out.println("Order Item Not Found");
//		}
//
//		List<OrderItem> allOrderItems = oi.getAllOrderItems();
//		for (OrderItem item : allOrderItems) {
//			System.out.println(item);
//		}
//
//		oi.deleteOrderItem(3);
//		System.out.println("ORDER ITEM DELETED");
	}
}
