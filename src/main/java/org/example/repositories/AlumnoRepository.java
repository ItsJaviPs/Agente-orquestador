package org.example.repositories;

import org.example.SessionFactoryProvider;
import org.example.models.Alumno;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AlumnoRepository implements Repository<Alumno> {

    @Override
    public void guardar(Alumno alumno) {
        Transaction tx = null;
        try (Session session = SessionFactoryProvider.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(alumno);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public List<Alumno> listarTodos() {
        try (Session session = SessionFactoryProvider.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select distinct a from Alumno a left join fetch a.notas order by a.nombre",
                    Alumno.class).getResultList();
        }
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        try (Session session = SessionFactoryProvider.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select distinct a from Alumno a left join fetch a.notas " +
                            "where lower(a.nombre) like lower(:nombre) order by a.nombre",
                    Alumno.class)
                    .setParameter("nombre", "%" + nombre.trim() + "%")
                    .getResultList();
        }
    }
}
