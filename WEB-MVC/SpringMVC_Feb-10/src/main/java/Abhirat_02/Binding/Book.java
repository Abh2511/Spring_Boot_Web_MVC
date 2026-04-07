package Abhirat_02.Binding;

public class Book {
	
	
	private String bookName;
	
	private String bookPrice;
	
	private String bookAuthor;

	/**
	 * @return the bookName
	 */
	public String getBookName() {
		return bookName;
	}

	/**
	 * @param bookName the bookName to set
	 */
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	/**
	 * @return the bookPrice
	 */
	public String getBookPrice() {
		return bookPrice;
	}

	/**
	 * @param bookPrice the bookPrice to set
	 */
	public void setBookPrice(String bookPrice) {
		this.bookPrice = bookPrice;
	}

	/**
	 * @return the bookAuthor
	 */
	public String getBookAuthor() {
		return bookAuthor;
	}

	/**
	 * @param bookAuthor the bookAuthor to set
	 */
	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	@Override
	public String toString() {
		return "Book [" + (bookName != null ? "bookName=" + bookName + ", " : "")
				+ (bookPrice != null ? "bookPrice=" + bookPrice + ", " : "")
				+ (bookAuthor != null ? "bookAuthor=" + bookAuthor : "") + "]";
	}
	
	
	

}
