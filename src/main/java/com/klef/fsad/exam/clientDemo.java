package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class clientDemo {

public static void main(String[] args)
{

SessionFactory factory = new Configuration()
.configure("hibernate.cfg.xml")
.addAnnotatedClass(hospital.class)
.buildSessionFactory();

Session session = factory.getCurrentSession();

try {

hospital h = new hospital("Apollo","Multi Speciality",new Date(),"Active");

session.beginTransaction();
session.save(h);
session.getTransaction().commit();

System.out.println("Inserted ID : "+h.getId());

Session session2 = factory.getCurrentSession();
session2.beginTransaction();

hospital hospital = session2.get(hospital.class,h.getId());

System.out.println("Name : "+hospital.getName());
System.out.println("Status : "+hospital.getStatus());

session2.getTransaction().commit();

}
finally {
factory.close();
}

}

}