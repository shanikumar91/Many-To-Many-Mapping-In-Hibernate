package com.radhey.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.radhey.config.HibernateConfig;
import com.radhey.entity.Address;
import com.radhey.entity.Employee;

public class Main {
	public static void main(String[] args) {
		System.out.println("hare krishna");
		Employee emp = new Employee();
		emp.setName("Krishna");
		emp.setGender("male");
		emp.setSalary(80000);
		emp.setCountry("India");
		
		Employee emp1 = new Employee();
		emp1.setName("Radha");
		emp1.setGender("female");
		emp1.setSalary(90000);
		emp1.setCountry("India");
		
		Address add = new Address();
		add.setCity("Varandavan");
		add.setState("UP");
		
		Address add1 = new Address();
		add1.setCity("Barsana");
		add1.setState("UP");
		
		List<Employee> empList = new ArrayList<Employee>();
		List<Address>  addList = new ArrayList<Address>();
		
		empList.add(emp);
		empList.add(emp1);
		
		addList.add(add);
		addList.add(add1);
		
		emp.setAddresses(addList);
		emp1.setAddresses(addList);
		
		add.setEmployees(empList);
		add1.setEmployees(empList);

		
		SessionFactory sessionFactory = HibernateConfig.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();

		session.persist(emp);
		session.persist(emp1);
		session.persist(add);
		session.persist(add1);
		
		transaction.commit();
		
		session.close();
		System.out.println("hare Ram");
	}
}
