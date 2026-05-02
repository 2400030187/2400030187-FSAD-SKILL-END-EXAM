package com.klef.fsad.exam;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
	
	
	    public static void main(String[] args)
	    {
	        SessionFactory sf =
	                new Configuration()
	                .configure()
	                .buildSessionFactory();

	        Session session = sf.openSession();


	        Transaction tx = session.beginTransaction();

	        Shipment s = new Shipment();

	        s.setId(101);
	        s.setName("Laptop");
	        s.setDate("02-05-2026");
	        s.setStatus("Delivered");
	        s.setSource("Hyderabad");
	        s.setDestination("Vijayawada");

	        session.persist(s);

	        tx.commit();

	        System.out.println("Record Inserted");


	        Transaction tx2 = session.beginTransaction();

	        Query q = session.createQuery(
	                "delete from Shipment where id=:sid");

	        q.setParameter("sid", 101);

	        int n = q.executeUpdate();

	        tx2.commit();

	        System.out.println(n + " Record Deleted");

	        session.close();
	        sf.close();
	    }
	}


