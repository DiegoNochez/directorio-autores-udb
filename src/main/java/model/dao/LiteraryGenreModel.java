package model.dao;

import jakarta.persistence.*;
import java.util.List;
import model.entity.LiteraryGenre;

/**
 * Modelo de datos para LiteraryGenre.
 * Operaciones sobre la tabla 'literarygenre'.
 * @author Persona 1
 */
public class LiteraryGenreModel {

    private static final String PERSISTENCE_UNIT = "AuthorsPU";

    // Retorna todos los géneros ordenados por nombre
    public List<LiteraryGenre> getAllGenres() {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em  = emf.createEntityManager();
            TypedQuery<LiteraryGenre> query = em.createQuery(
                "SELECT g FROM LiteraryGenre g ORDER BY g.genreName", LiteraryGenre.class
            );
            return query.getResultList();
        } finally {
            if (em  != null) em.close();
            if (emf != null) emf.close();
        }
    }

    // Busca un género por ID
    public LiteraryGenre findById(Integer id) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em  = emf.createEntityManager();
            return em.find(LiteraryGenre.class, id);
        } finally {
            if (em  != null) em.close();
            if (emf != null) emf.close();
        }
    }

    // Inserta un nuevo género
    public boolean insertGenre(LiteraryGenre genre) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        EntityTransaction tx = null;
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
            em  = emf.createEntityManager();
            tx  = em.getTransaction();
            tx.begin();
            em.persist(genre);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (em  != null) em.close();
            if (emf != null) emf.close();
        }
    }
}