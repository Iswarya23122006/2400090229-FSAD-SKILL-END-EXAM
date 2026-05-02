package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Scanner;

public class ClientDemo {

    // INSERT
    public static int insertProject(Project project) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;
        int id = 0;

        try {
            tx = session.beginTransaction();
            id = (int) session.save(project);
            tx.commit();
            System.out.println("Inserted ID: " + id);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Insert Error");
        } finally {
            session.close();
        }
        return id;
    }

    // VIEW BY ID
    public static void viewProjectById(int id) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        Project p = session.get(Project.class, id);

        if (p != null) {
            System.out.println("\nProject Details:");
            System.out.println("ID: " + p.getId());
            System.out.println("Name: " + p.getName());
            System.out.println("Status: " + p.getStatus());
        } else {
            System.out.println("No Project Found");
        }

        session.close();
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- Enter Project Details ---");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Status: ");
        String status = sc.nextLine();

        System.out.print("Budget: ");
        double budget = sc.nextDouble();
        sc.nextLine();

        System.out.print("Manager: ");
        String manager = sc.nextLine();

        System.out.print("Team Size: ");
        int teamSize = sc.nextInt();

        // Create object
        Project p = new Project(
                name,
                desc,
                LocalDate.now(),
                status,
                budget,
                manager,
                teamSize
        );

        // Insert
        int id = insertProject(p);

        // View
        viewProjectById(id);

        sc.close();
        HibernateUtil.shutdown();
    }
}