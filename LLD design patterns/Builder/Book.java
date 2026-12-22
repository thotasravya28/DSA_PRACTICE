package Builder;

public class Book {

    String bookname;
    String author;
    int pages;

    public Book(String bookname, String author, int pages) {
        this.bookname = bookname;
        this.author = author;
        this.pages = pages;
    }

    public static class Builder {

    private String bookname;
    private String author;
    private int pages;

    public Builder setBookname(String bookname) {
        this.bookname = bookname;
        return this;
    }

    public Builder setAuthor(String author) {
        this.author = author;
        return this;
    }

    public Builder setPages(int pages) {
        this.pages = pages;
        return this;
    }

    public Book build() {
        return new Book(bookname, author, pages);
    }

}

}
