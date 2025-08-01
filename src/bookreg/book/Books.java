package bookreg.book;

public class Books {
	private String bkIbn;
	private String author;
	private String title;
	private String yearpub;
	public Books(String bkIbn, String author, String title, String yearpub) {
		super();
		this.bkIbn = bkIbn;
		this.author = author;
		this.title = title;
		this.yearpub = yearpub;
	}
	public String getBkIbn() {
		return bkIbn;
	}
	public void setBkIbn(String bkIbn) {
		this.bkIbn = bkIbn;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getYearpub() {
		return yearpub;
	}
	public void setYearpub(String yearpub) {
		this.yearpub = yearpub;
	}
	

	

	

}
