package app.orm.mvc.dao;

import java.util.List;

import app.orm.mvc.model.Book;


public interface BookDao {
	
	int insertBook(Book book);
	boolean modifyBook(Book book);
	Book getOneBook(int bookId);
	List<Book> getAllBooks();
	int deleteOneBook(int bookId);
}