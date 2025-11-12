package com.example.hogwarts_bien;

import com.example.hogwarts_bien.models.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {
        // Creamos la configuracion
        Configuration configuration = new Configuration();

        configuration.configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Person.class);


        // pasa de configuracion a SessionFactory para poder establecer las conexiones
        try (
                SessionFactory sessionFactory = configuration.buildSessionFactory()
        ) {
            // crea la sesion a partir de session factory
            Session session = sessionFactory.openSession();

            // empezamos la transaccion
            session.beginTransaction();

            // guardar nueva persona
            session.persist(new Person(
                    150,
                    "James",
                    "Sirius Potter",
                    4
            ));

            // performar accion de guardar
            session.getTransaction().commit();
        }



    }

}
