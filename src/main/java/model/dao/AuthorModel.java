package model.dao;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;
import model.entity.Author;

public class AuthorModel {

    private static final String PERSISTENCE_UNIT = "AuthorsPU";

    // Crea un EntityManager por operación para manejar la conexión correctamente
    private EntityManager getEntityManager() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        return emf.createEntityManager();
    }

    // Retorna todos los autores ordenados por ID
    public List<Author> getAllAuthors() {
        EntityManager em = getEntityManager();
        List<Author> authors = null;
        try {
            TypedQuery<Author> query = em.createQuery(
                "SELECT a FROM Author a JOIN FETCH a.literaryGenre ORDER BY a.idAuthor ASC",
                Author.class
            );
            authors = query.getResultList();
        } catch (Exception e) {
            System.err.println("[AuthorModel] Error al obtener autores: " + e.getMessage());
        } finally {
            em.close();
        }
        return authors;
    }

    // Inserta un nuevo autor en la base de datos
    public boolean insertAuthor(Author author) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(author);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("[AuthorModel] Error al insertar autor: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    // Actualiza los datos de un autor existente
    public boolean updateAuthor(Author author) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(author);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("[AuthorModel] Error al actualizar autor: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    // Elimina un autor por su ID
    public boolean deleteAuthor(Integer idAuthor) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Author author = em.find(Author.class, idAuthor);
            if (author != null) {
                em.remove(author);
                tx.commit();
                return true;
            } else {
                tx.rollback();
                return false;
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("[AuthorModel] Error al eliminar autor: " + e.getMessage());
            return false;
        } finally {
            em.close();
        }
    }

    // Filtra autores por género literario (usado en el AJAX del dropdown)
    public List<Author> getAuthorsByGenre(Integer idGenre) {
        EntityManager em = getEntityManager();
        List<Author> authors = null;
        try {
            TypedQuery<Author> query = em.createQuery(
                "SELECT a FROM Author a JOIN FETCH a.literaryGenre g " +
                "WHERE g.idGenre = :idGenre ORDER BY a.idAuthor ASC",
                Author.class
            );
            query.setParameter("idGenre", idGenre);
            authors = query.getResultList();
        } catch (Exception e) {
            System.err.println("[AuthorModel] Error al filtrar por género: " + e.getMessage());
        } finally {
            em.close();
        }
        return authors;
    }

    // Verifica si ya existe un autor con el mismo nombre y fecha de nacimiento
    public boolean authorExists(String name, Date birthdate) {
        EntityManager em = getEntityManager();
        boolean exists = false;
        try {
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(a) FROM Author a " +
                "WHERE LOWER(a.name) = LOWER(:name) AND a.birthdate = :birthdate",
                Long.class
            );
            query.setParameter("name", name.trim());
            query.setParameter("birthdate", birthdate);
            Long count = query.getSingleResult();
            exists = count > 0;
        } catch (Exception e) {
            System.err.println("[AuthorModel] Error al verificar duplicado: " + e.getMessage());
        } finally {
            em.close();
        }
        return exists;
    }

    // Busca un autor por su ID (útil para cargar datos al editar)
    public Author findAuthorById(Integer idAuthor) {
        EntityManager em = getEntityManager();
        Author author = null;
        try {
            author = em.find(Author.class, idAuthor);
        } catch (Exception e) {
            System.err.println("[AuthorModel] Error al buscar autor por ID: " + e.getMessage());
        } finally {
            em.close();
        }
        return author;
    }
}