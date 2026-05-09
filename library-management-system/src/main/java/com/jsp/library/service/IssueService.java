package com.jsp.library.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jsp.library.dao.BookDao;
import com.jsp.library.dao.IssueDao;
import com.jsp.library.dao.StudentDao;
import com.jsp.library.entity.Book;
import com.jsp.library.entity.Issue;
import com.jsp.library.entity.Student;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class IssueService {

	private final BookDao bookDao;
	private final StudentDao studentDao;
	private final IssueDao issueDao;
	
	public void saveissue(int bookid,int studentid) {
		Book book = bookDao.fetchBookbyid(bookid);
		Student student = studentDao.fetchStuentbyid(studentid);
		//checking whether a student or book is present in the DB
		if(book == null || student == null) {
			System.out.println("invalid student or book");
			return;
		}
		//checking whether the book is already issued for the same student or not
		Issue activeIssues = issueDao.findActiveIssues(bookid, studentid);
		if(activeIssues != null) {
			System.out.println("The book is already issued for the same student");
			return;
		}
		//checking the book copies are available or not
		if(book.getAvailabaleCopies()>0) {
			Issue issue = new Issue();
			issue.setBook(book);
			issue.setStudent(student);
			issue.setIssueDate(LocalDate.now());
			issue.setStatus("ISSUED");
			book.setAvailabaleCopies(book.getAvailabaleCopies()-1);
			issueDao.saveIssue(issue);
			bookDao.updatebook(book);
		}
}
	public List<Issue> fetchallissues() {
		return issueDao.fetchall();
	}
	public Issue findissuebyid(int id) {
		return issueDao.fetchbyid(id);
	}
	public void returnBook(int id) {
		Issue issue = issueDao.fetchbyid(id);
		if(issue == null)
			return;
		
		issue.setReturnDate(LocalDate.now());
		issue.setStatus("RETURNED");
		Book book = issue.getBook();
		book.setAvailabaleCopies(book.getAvailabaleCopies()+1);
		
		issueDao.update(issue);
		bookDao.updatebook(book);
	}
}
