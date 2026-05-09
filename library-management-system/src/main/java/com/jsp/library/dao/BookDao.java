package com.jsp.library.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.stereotype.Repository;

import com.jsp.library.entity.Book;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class BookDao {

	private final EntityManager entityManager;
	
	public void saveBook(Book book) {
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(book);
		entityTransaction.commit();
	}
		
		public Book fetchBookbyid(int id) {
		return	entityManager.find(Book.class,id);
	}
		public List<Book> fetchALLBooks() {
//			 Query query = entityManager.createQuery("Select b from Book b ");
//			 List<Book> List = query.getResultList();
//			 return List;
			return entityManager.createQuery("Select b from Book b", Book.class).getResultList();
		}
		public void updatebook(Book book) {
			EntityTransaction entityTransaction = entityManager.getTransaction();
			entityTransaction.begin();
			entityManager.merge(book);
			entityTransaction.commit();
		}
}
