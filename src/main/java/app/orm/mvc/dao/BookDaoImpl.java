package app.orm.mvc.dao;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import app.orm.mvc.model.Book;
import jakarta.transaction.Transactional;

@Transactional
public class BookDaoImpl implements BookDao {

	@Autowired
	private SessionFactory sessionFactory;
	
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory=sessionFactory;
	}
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public int insertBook(Book book) {

	    getSession().persist(book);   
	    return book.getBookId(); 
		
	}

	@Override
	public boolean modifyBook(Book book) {
		getSession().merge(book);
		return true;
	}

	@Override
	public Book getOneBook(int bookId) {
		return getSession().get(Book.class,bookId);
	}
	@Override
	public List<Book> getAllBooks() {
		return getSession().createQuery("from Book", Book.class).list();
	}

	@Override
	public int deleteOneBook(int bookId) {
		Book book = getSession().find(Book.class, bookId);

	    if (book != null) {
	        getSession().remove(book);  
	        return 1;
	    
	}
	return 0;
}
}
