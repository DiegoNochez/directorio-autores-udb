package model.dao;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;
import model.entity.Author;

/**
 * Modelo de datos para Author.
 * Operaciones CRUD sobre la tabla 'author'.
 * 
 * TODO - Persona 2: Implementar todos los métodos.
 * @author Persona 2
 */
public class AuthorModel {

    private static final String PERSISTENCE_UNIT = "AuthorsPU";

    // Retorna todos los autores
    public List<Author> getAllAuthors() {
        // TODO Persona 2: implementar
        return null;
    }

    // Inserta un nuevo autor
    public boolean insertAuthor(Author author) {
        // TODO Persona 2: implementar
        return false;
    }

    // Actualiza un autor existente
    public boolean updateAuthor(Author author) {
        // TODO Persona 2: implementar
        return false;
    }

    // Elimina un autor por ID
    public boolean deleteAuthor(Integer idAuthor) {
        // TODO Persona 2: implementar
        return false;
    }

    // Filtra autores por género (para AJAX)
    public List<Author> getAuthorsByGenre(Integer idGenre) {
        // TODO Persona 2: implementar
        return null;
    }

    // Verifica si ya existe un autor con mismo nombre y fecha
    public boolean authorExists(String name, Date birthdate) {
        // TODO Persona 2: implementar
        return false;
    }
}