package com.entity;

public class BookDtls {

	private int BookId;
	private String BookName;
	private String Author;
	private String Price;
	private String BookCategory;
	private String Status;
	private String PhotoName;
	private String email;
	public BookDtls() {
		super();
		// TODO Auto-generated constructor stub
	}
	public BookDtls(String bookName, String author, String price, String bookCategory, String status, String photoName,
			String email) {
		super();
		BookName = bookName;
		Author = author;
		Price = price;
		BookCategory = bookCategory;
		Status = status;
		PhotoName = photoName;
		this.email = email;
	}
	public int getBookId() {
		return BookId;
	}
	public void setBookId(int bookId) {
		BookId = bookId;
	}
	public String getBookName() {
		return BookName;
	}
	public void setBookName(String bookName) {
		BookName = bookName;
	}
	public String getAuthor() {
		return Author;
	}
	public void setAuthor(String author) {
		Author = author;
	}
	public String getPrice() {
		return Price;
	}
	public void setPrice(String price) {
		Price = price;
	}
	public String getBookCategory() {
		return BookCategory;
	}
	public void setBookCategory(String bookCategory) {
		BookCategory = bookCategory;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public String getPhotoName() {
		return PhotoName;
	}
	public void setPhotoName(String photoName) {
		PhotoName = photoName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "BookDtls [BookId=" + BookId + ", BookName=" + BookName + ", Author=" + Author + ", Price=" + Price
				+ ", BookCategory=" + BookCategory + ", Status=" + Status + ", PhotoName=" + PhotoName + ", email="
				+ email + "]";
	}
	
	
}
