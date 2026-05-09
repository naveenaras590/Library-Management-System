package com.jsp.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jsp.library.dao.BookDao;
import com.jsp.library.entity.Book;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookService {

	private final BookDao bookDao;
	
	public void saveBook(Book book) {
		bookDao.saveBook(book);
	}
	
	public Book fetchBookbyid(int id) {
		return bookDao.fetchBookbyid(id);
	}
	
	public List<Book> fetchALLBooks() {
		return bookDao.fetchALLBooks();
	}
	public void updatebook(Book book) {
		bookDao.updatebook(book);
	}
}
