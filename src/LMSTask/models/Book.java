package LMSTask.models;

import LMSTask.service.Genre;

public class Book {
    private Long id;
    private String autor;
    private Genre genre;
    private String name;

    public Book() {
    }

    public Book(Long id, String autor, Genre genre, String name) {
        this.id = id;
        this.autor = autor;
        this.genre = genre;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Book(" +
                "Id: " + id +
                ", autor: '" + autor + '\'' +
                ", genre: " + genre +
                ')';
    }
}
