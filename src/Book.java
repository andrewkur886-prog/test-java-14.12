import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN не должен быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название книги не должно быть пустым");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Автор не должен быть пустым");
        }
        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("Год издания должен быть от 1450 до 2026");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше 0");
        }




        this.isbn = isbn.strip();
        this.title = title.strip();
        this.author = author.strip();
        this.year = year;
        this.pages = pages;
    }




    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }






    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }






    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }





    @Override
    public String toString() {
        return String.format(
                "Book{isbn='%s', title='%s', author='%s', year=%d, pages=%d}",
                isbn, title, author, year, pages
        );
    }
}

