package cg.demo.Assessment1;

import java.util.List;

import cg.demo.Assessment1.entities.Customer;
import cg.demo.Assessment1.entities.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class OrderDaoImpl implements iOrderDao{

	EntityManagerFactory emf= Persistence.createEntityManagerFactory("JPA-PU");
	EntityManager em= emf.createEntityManager();
	
	@Override
	public boolean addOrder(Order order, int custId) {

	    em.getTransaction().begin();

	    Customer cust = em.find(Customer.class, custId);

	    if (cust == null) {

	        cust = new Customer();
	        cust.setCustomer_id(custId);
	        cust.setCustomer_name("Default_Customer");

	        em.persist(cust);
	    }

	    order.setCustomer(cust);

	    em.persist(order);

	    em.getTransaction().commit();

	    return true;
	}

	@Override
	public Order getOrder(int orderId) {

	    Order order = em.find(Order.class, orderId);

	    if(order == null) {
	        System.out.println("not found");
	    } 
	    else {
	        System.out.println(order);
	    }

	    return order;
	}

	@Override
	public List<Order> getOrders(String custName) {

	    String jpql = "SELECT o FROM Order o WHERE o.customer.customer_name = :name";

	    Query q = em.createQuery(jpql);
	    q.setParameter("name", custName);

	    List<Order> orders = q.getResultList();

	    return orders;
	}

}
