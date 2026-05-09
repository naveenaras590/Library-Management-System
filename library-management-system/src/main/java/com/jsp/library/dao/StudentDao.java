package com.jsp.library.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.stereotype.Repository;

import com.jsp.library.entity.Student;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class StudentDao {

	private final EntityManager entityManager;
	
	public void saveStudent(Student student) {
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(student);
		entityTransaction.commit();
	}
	public Student fetchStuentbyid(int id) {
		return entityManager.find(Student.class, id);
	}
	public List<Student> fetchallStudent() {
		return entityManager.createQuery("select s from Student s",Student.class).getResultList();
	}
	public void updateStudent(Student student) {
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.merge(student);
		entityTransaction.commit();
	}
}
