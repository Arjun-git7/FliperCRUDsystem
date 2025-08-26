package org.modal;

//import lombok.Getter;
//import lombok.Setter;
import lombok.*;
import jakarta.persistance.*;


@Entity
@Data
public class Book {

    @Id
    @GeneratedValue (stratergy=GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private int publishedYear ;
    private String genre;

    public Book(String title, String author, int publishedYear , String genre){

        this.title = title;
        this.author=author;
        this.publishedYear =publishedYear ;
        this.genre=genre;
    }


}
