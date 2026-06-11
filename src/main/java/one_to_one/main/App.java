package one_to_one.main;



import org.hibernate.Session;
import org.hibernate.Transaction;

import one_to_one.entity.Employee;
import one_to_one.entity.Laptop;
import one_to_one.util.Create_Sessionfactory;

public class App {
	public static void main(String[] args) {
		
		Session session=Create_Sessionfactory.getsessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		
		//create Laptop
		
		Laptop laptop=new Laptop();
		laptop.setLaptopname("dell");
		
		//Create employee
		
		Employee emp=new Employee();
		emp.setName("Rahul");
		
		
		//link
		
		emp.setLaptop(laptop);
		
		//insert
		
		session.persist(emp);
		
		//save
		tx.commit();
		
		session.close();
		
		
		
		System.out.println("One-to-One data inserted successfully!");
	}

}
