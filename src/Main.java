import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // 1. Создаём 5–6 объектов
        Book b1 = new Book("978-1", "Война и мир", "Лев Толстой", 1869, 1225);
        Book b2 = new Book("978-2", "Анна Каренина", "Лев Толстой", 1877, 864);
        Book b3 = new Book("978-3", "Мастер и Маргарита", "Михаил Булгаков", 1967, 384);
        Book b4 = new Book("978-4", "Преступление и наказание", "Фёдор Достоевский", 1866, 671);
        Book b5 = new Book("978-5", "Собачье сердце", "Михаил Булгаков", 1925, 160);
        Book b6 = new Book("978-6", "Идиот", "Фёдор Достоевский", 1869, 640);

        // 2. Добавляем книги
        library.add(b1);
        library.add(b2);
        library.add(b3);
        library.add(b4);
        library.add(b5);
        library.add(b6);

        // 3. Вызываем методы Library и выводим результаты
        System.out.println("=== Поиск по ISBN (найдено) ===");
        System.out.println(library.findByIsbn("978-3").orElse(null));

        System.out.println("=== Поиск по ISBN (не найдено) ===");
        System.out.println(library.findByIsbn("999-9"));

        System.out.println("=== Все книги ===");
        List<Book> allBooks = library.getAll();
        allBooks.forEach(System.out::println);

        System.out.println("=== Книги Льва Толстого по году ===");
        System.out.println(library.titlesByAuthor("Лев Толстой"));

        System.out.println("=== Группировка по авторам ===");
        Map<String, List<Book>> grouped = library.groupByAuthor();
        grouped.forEach((author, list) -> {
            System.out.println(author + " -> " + list.size() + " книг(и)");
        });

        System.out.println("=== Удаление книги 978-2 ===");
        boolean removed = library.remove("978-2");
        System.out.println("Удалена? " + removed);
        System.out.println("Повторное удаление: " + library.remove("978-2"));

        // 4. Обработка ошибок через try/catch

        // Ошибка 1: некорректные данные в конструкторе
        System.out.println("=== Ошибка конструктора ===");
        try {
            new Book("978-7", "", "Автор", 2000, 100); // пустое название
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано: " + e.getMessage());
        }

        // Ошибка 2: добавление дубликата
        System.out.println("=== Ошибка дубликата ===");
        try {
            library.add(new Book("978-1", "Другая книга", "Другой автор", 2020, 200));
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано: " + e.getMessage());
        }
    }
}