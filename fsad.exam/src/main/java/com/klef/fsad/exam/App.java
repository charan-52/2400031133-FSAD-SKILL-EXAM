package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class App 
{
 public static void main(String[] args) 
 {
  Configuration cfg = new Configuration().configure();
  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert record
  payment p = new payment();
  p.setName("Charan");
  p.setDate(new Date());
  p.setStatus("SUCCESS");

  session.save(p);
  System.out.println("Record Inserted");

  // HQL delete using named parameter
  String hql = "delete from Payment where id=:pid";

  Query query = session.createQuery(hql);
  query.setParameter("pid", 1);

  int result = query.executeUpdate();
  System.out.println(result + " Record Deleted");

  tx.commit();

  session.close();
  sf.close();
 }
}