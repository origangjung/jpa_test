package jsy.jpa.model;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name="book")
@Getter
@NoArgsConstructor
@ToString
public class Book implements Serializable {

    @Setter
    @Id
    @Column(name="book_id")
    private Long bookId;

    @Setter
    @Column(name="title")
    private String title;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;
}

