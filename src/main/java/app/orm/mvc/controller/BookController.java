package app.orm.mvc.controller;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import app.orm.mvc.dao.BookDao;
import app.orm.mvc.model.Book;



@Controller
@RequestMapping("/book")
public class BookController {

	@Autowired
	BookDao bookDao;

//	@PostMapping("/add")
//	public ModelAndView addBook(
//			@RequestParam("book_name") String bookName,
//			@RequestParam("book_price") String bookPrice,
//			@RequestParam("no_of_copies") String noOfCopies,
//			@RequestParam("date_of_publication") String dateOfPublication,
//			ModelAndView mView
//			) {
//		System.out.println(bookName);
//		System.out.println(bookPrice);
//		System.out.println(noOfCopies);
//		System.out.println(dateOfPublication);
//		
//		
//		Book book=new Book();
//		book.setBookName(bookName);
//		book.setBookPrice(Double.parseDouble(bookPrice));
//		
//		int numberOfCopies=Integer.parseInt(noOfCopies);
//		book.setNoOfCopies(numberOfCopies);
//		book.setDateOfPublication(Date.valueOf(dateOfPublication));
//		
//		book.setInStock(numberOfCopies>0);
//		
//		
//		int result= bookDao.insertBook(book);
//		System.out.println("Result: "+ result);
//		
//		if(result>0) {
//			List<Book> booksList=bookDao.getAllBooks();
//			mView.addObject("books", booksList);
//			mView.addObject("message", "book added successfully");
//			mView.setViewName("book_dashboard");
//		}else {
//			mView.addObject("message", "Book not added");
//			mView.setViewName("book_add");
//		}
//		
//		return mView;
//		
//	}

	@PostMapping("/add")
	public ModelAndView addBook(@RequestParam("book_name") String bookName,
			@RequestParam("book_price") double bookPrice, 
			@RequestParam("no_of_copies") int noOfCopies,
			@RequestParam("date_of_publication") LocalDate dateOfPublication, ModelAndView mView) {
		System.out.println(bookName);
		System.out.println(bookPrice);
		System.out.println(noOfCopies);
		System.out.println(dateOfPublication);

		Book book = new Book();
		book.setBookName(bookName);
		book.setBookPrice(bookPrice);

		book.setNoOfCopies(noOfCopies);
		book.setDateOfPublication(dateOfPublication);

		book.setInStock(noOfCopies > 0);

		int result = bookDao.insertBook(book);
		System.out.println("Result: " + result);

		if (result > 0) {
			List<Book> booksList = bookDao.getAllBooks();
			mView.addObject("books", booksList);
			mView.addObject("message", "book added successfully");
			mView.setViewName("book_dashboard");
		} else {
			mView.addObject("message", "Book not added");
			mView.setViewName("book_add");
		}

		return mView;

	}

	@GetMapping("/delete/{bookId}")
	public ModelAndView deleteBook(@PathVariable("bookId") String bookId, ModelAndView mView) {
		mView.setViewName("book_dashboard");
		if (bookDao.deleteOneBook(Integer.parseInt(bookId)) == 1) {
			mView.addObject("message", "book deleted successfully");
		} else {
			mView.addObject("message", "book not deleted");
		}
		List<Book> booksList = bookDao.getAllBooks();
		mView.addObject("books", booksList);

		return mView;
	}

	@PostMapping("/update")
	public ModelAndView updateBook(@ModelAttribute Book book, ModelAndView mView) {

		System.out.println(book);
		String destination="";
		String message="";
		
		book.setInStock(book.getNoOfCopies()>0);
		if(bookDao.modifyBook(book)) {
			destination="book_dashboard";
			message="Book updated successfully";
			List<Book> booksList = bookDao.getAllBooks();
			mView.addObject("books", booksList);
		}else {
			destination="book_update";
			message="Book not updated";
		}
		mView.setViewName(destination);
		mView.addObject("message",message);
		return mView;
	}
}
