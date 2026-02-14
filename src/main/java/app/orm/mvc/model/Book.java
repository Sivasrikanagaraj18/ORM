package app.orm.mvc.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "book_details")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private int bookId;

    @Column(name = "book_name", length = 50, unique = true, nullable = false)
    private String bookName;

    @Column(name = "book_price", nullable = false)
    private double bookPrice;

    @Column(name = "no_of_copies", nullable = false)
    private int noOfCopies;

    @Column(name = "in_stock", nullable = false)
    private boolean inStock;

    @Column(name = "date_of_publication")
    private LocalDate dateOfPublication;

    // Default Constructor
    public Book() {
    }

    // Constructor without ID
    public Book(String bookName, double bookPrice, int noOfCopies,
                boolean inStock, LocalDate dateOfPublication) {
        this.bookName = bookName;
        this.bookPrice = bookPrice;
        this.noOfCopies = noOfCopies;
        this.inStock = inStock;
        this.dateOfPublication = dateOfPublication;
    }

    // Constructor with ID
    public Book(int bookId, String bookName, double bookPrice,
                int noOfCopies, boolean inStock,
                LocalDate dateOfPublication) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookPrice = bookPrice;
        this.noOfCopies = noOfCopies;
        this.inStock = inStock;
        this.dateOfPublication = dateOfPublication;
    }

    // Getters and Setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public double getBookPrice() {
        return bookPrice;
    }

    public void setBookPrice(double bookPrice) {
        this.bookPrice = bookPrice;
    }

    public int getNoOfCopies() {
        return noOfCopies;
    }

    public void setNoOfCopies(int noOfCopies) {
        this.noOfCopies = noOfCopies;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public LocalDate getDateOfPublication() {
        return dateOfPublication;
    }

    public void setDateOfPublication(LocalDate dateOfPublication) {
        this.dateOfPublication = dateOfPublication;
    }

    @Override
    public String toString() {
        return "Book [bookId=" + bookId +
                ", bookName=" + bookName +
                ", bookPrice=" + bookPrice +
                ", noOfCopies=" + noOfCopies +
                ", inStock=" + inStock +
                ", dateOfPublication=" + dateOfPublication + "]";
    }
}
