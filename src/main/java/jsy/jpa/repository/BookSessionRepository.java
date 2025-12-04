package jsy.jpa.repository;

import jakarta.persistence.*;
import jsy.jpa.model.Book;
import java.util.*;

public class BookSessionRepository {
	private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jsy_jpa");
	
	private EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
	public Book selectBookByPrimaryKey(Long bookId) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Book.class, bookId);
		} finally {
			em.close();
		}
	}
	
	public Integer insertBook(Book book) {
		EntityManager em = getEntityManager();
		EntityTransaction tx = em.getTransaction();
		
		try {
			tx.begin();
			em.persist(book);
			tx.commit();
			return 1;
		} catch(Exception e) {
			if(tx.isActive()) {
				tx.rollback();
			}
			throw e;
		} finally {
			em.close();
		}
	}
}
