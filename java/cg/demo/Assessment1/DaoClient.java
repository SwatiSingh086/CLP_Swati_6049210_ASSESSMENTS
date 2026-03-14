package cg.demo.Assessment1;


import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import cg.demo.Assessment1.entities.Customer;
import cg.demo.Assessment1.entities.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DaoClient {
	
	
	static OrderDaoImpl dao= new OrderDaoImpl();
	static Scanner sc= new Scanner(System.in);
	
    static EntityManagerFactory emf= Persistence.createEntityManagerFactory("JPA-PU");
    static EntityManager em= emf.createEntityManager();

    public static void main(String[] args) {

                
        String opt = null;
        do {
            System.out.println("1-ADD");
            System.out.println("2--VIEW BY ORDER ID");
            System.out.println("3--VIEW BY CUSTOMER NAME");
            int mtype = sc.nextInt();
            processMenu(mtype);
            System.out.println("press y to continue");
            opt = sc.next();
        } while(opt.equalsIgnoreCase("y"));
    }

    
	
	public static void processMenu(int mtype) {
		switch(mtype) {

		case 1:
		    System.out.println("Enter Order Amount");
		    double oamt = sc.nextDouble();

		    System.out.println("Enter Customer Id");
		    int id = sc.nextInt();

		    Order order = new Order();
		    order.setOrder_amt(oamt);
		    order.setOrder_date(LocalDate.now());

		    dao.addOrder(order,id);
		    break;
			
		case 2:
			
			System.out.println("Enter Order Id");
			int oid1= sc.nextInt();
			
			System.out.println(dao.getOrder(oid1));
			break;
			
		case 3:
			System.out.println("Enter customer name");
			String name= sc.next();
			
			List<Order> orders= dao.getOrders(name);
			 for(Order o : orders) {
		            System.out.println(o);
		        }
		
			break;
			
			
		default:
			System.out.println("Invalid option");
		}
	
	}

}
