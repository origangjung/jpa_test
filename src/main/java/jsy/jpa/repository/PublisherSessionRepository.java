package jsy.jpa.repository;

import jsy.jpa.model.Publisher;
import jakarta.persistence.*;
import java.util.List;
import java.util.Map;

public class PublisherSessionRepository {
	private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jsy_jpa");
	
	private EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
	public Publisher selectPublisherByPrimaryKey(Long publisherId) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Publisher.class, publisherId);
		} finally {
			em.close();
		}
	}
	
	public Integer insertPublisher(Publisher publisher) {
		EntityManager em = getEntityManager();
		EntityTransaction tx = em.getTransaction();
		
		try {
			tx.begin();
			em.persist(publisher);
			tx.commit();
			return 1;
		} catch (Exception e) {
			if(tx.isActive()) {
				tx.rollback();
			}
			throw e;
		} finally {
			em.close();
		}
	}
}
