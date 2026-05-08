package model.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * POJO - Entidad Author
 * Mapea la tabla 'author' de la base de datos Authors.
 * @author Persona 1
 */
@Entity
@Table(name = "author")
public class Author implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_author")
    private Integer idAuthor;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Temporal(TemporalType.DATE)
    @Column(name = "birthdate", nullable = false)
    private Date birthdate;

    @Column(name = "phone", nullable = false, length = 20)
    private String phone;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_genre", nullable = false)
    private LiteraryGenre literaryGenre;

    // Constructores
    public Author() {}

    public Author(String name, Date birthdate, String phone, LiteraryGenre literaryGenre) {
        this.name = name;
        this.birthdate = birthdate;
        this.phone = phone;
        this.literaryGenre = literaryGenre;
    }

    // Getters y Setters
    public Integer getIdAuthor() { return idAuthor; }
    public void setIdAuthor(Integer idAuthor) { this.idAuthor = idAuthor; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getBirthdate() { return birthdate; }
    public void setBirthdate(Date birthdate) { this.birthdate = birthdate; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LiteraryGenre getLiteraryGenre() { return literaryGenre; }
    public void setLiteraryGenre(LiteraryGenre literaryGenre) { this.literaryGenre = literaryGenre; }

    @Override
    public String toString() {
        return "Author{idAuthor=" + idAuthor +
               ", name='" + name + "'" +
               ", phone='" + phone + "'" +
               ", genre=" + (literaryGenre != null ? literaryGenre.getGenreName() : "null") + "}";
    }
}