package jsy.jpa.service;

import java.util.*;

import jsy.jpa.model.Book;
import jsy.jpa.repository.BookSessionRepository;

public class BookService {
	BookSessionRepository br = new BookSessionRepository();
	
	public Book selectBookByPrimaryKey(Long bookId) {
		return br.selectBookByPrimaryKey(bookId);
	}
	
	public Integer insertBook(Book book) {
		return br.insertBook(book);
	}
}
