package model.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;

/**
 * POJO - Entidad LiteraryGenre
 * Mapea la tabla 'literarygenre' de la base de datos Authors.
 * @author Persona 1
 */
@Entity
@Table(name = "literarygenre")
public class LiteraryGenre implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_genre")
    private Integer idGenre;

    @Column(name = "genre_name", nullable = false, length = 100)
    private String genreName;

    @OneToMany(mappedBy = "literaryGenre", fetch = FetchType.LAZY)
    private List<Author> authors;

    // Constructores
    public LiteraryGenre() {}

    public LiteraryGenre(String genreName) {
        this.genreName = genreName;
    }

    // Getters y Setters
    public Integer getIdGenre() { return idGenre; }
    public void setIdGenre(Integer idGenre) { this.idGenre = idGenre; }

    public String getGenreName() { return genreName; }
    public void setGenreName(String genreName) { this.genreName = genreName; }

    public List<Author> getAuthors() { return authors; }
    public void setAuthors(List<Author> authors) { this.authors = authors; }

    @Override
    public String toString() {
        return "LiteraryGenre{idGenre=" + idGenre + ", genreName='" + genreName + "'}";
    }
}