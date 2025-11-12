package com.example.hogwarts_bien;

import com.example.hogwarts_bien.models.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class EngadirFillos {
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

            // creamos una lista de personas para insertarlas una a una
            List<Person> personas = new ArrayList<>();
            personas.add(new Person(
                    150,
                    "James",
                    "Sirius Potter",
                    4
            ));
            personas.add(new Person(
                    151,
                    "Albus",
                    "Severus Potter",
                    4
            ));
            personas.add(new Person(
                    152,
                    "Lily",
                    "Luna Potter",
                    4
            ));

            // guardamos todas las personas de la lista
            personas.forEach(session::persist);
            // guardar nueva persona



            // performar accion de guardar
            session.getTransaction().commit();
        }



    }
}
