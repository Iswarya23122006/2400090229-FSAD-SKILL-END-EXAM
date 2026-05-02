package com.klef.fsad.exam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil - Provides a singleton SessionFactory instance.
 * Package: com.klef.fsad.exam
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            // Load configuration from hibernate.cfg.xml
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Project.class)
                    .buildSessionFactory();

            System.out.println("✔ SessionFactory created successfully.");
        } catch (Exception e) {
            System.err.println("✘ SessionFactory creation failed: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("✔ SessionFactory closed.");
        }
    }
}
