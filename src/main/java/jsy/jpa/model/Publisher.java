package jsy.jpa.model;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Table(name="publisher")
@SuppressWarnings("serial")
@Getter
@NoArgsConstructor
@ToString

public class Publisher implements Serializable {
	@Id
	@Column(name="publishser_id")
	private Long publisherId;
	@Setter
	@Column(name="name")
	private String Name;
	
	@OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL ,fetch = FetchType.EAGER)
	private List<Book> books;
	
	public void addBook(Book book) {
		books.add(book);
		book.setPublisher(this);
	}
}
