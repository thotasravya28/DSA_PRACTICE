package Builder;

public class Main {

    public static void main(String[] args) {
        Book.Builder builder = new Book.Builder();
        Book book = builder
                    .setBookname("Design Patterns")
                    .setAuthor("Erich Gamma")
                    .setPages(395)
                    .build();
        System.out.println("Book Name: " + book.bookname);
        System.out.println("Author: " + book.author);
        System.out.println("Pages: " + book.pages);
    }

}

