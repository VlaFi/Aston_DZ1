import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Иван", Arrays.asList(
                        new Book("Математика", 2010, 300),
                        new Book("Физика", 2005, 250),
                        new Book("Химия", 2015, 400),
                        new Book("Биология", 2008, 350),
                        new Book("История", 2012, 280)
                )),
                new Student("Мария", Arrays.asList(
                        new Book("Литература", 2018, 320),
                        new Book("География", 2003, 270),
                        new Book("Информатика", 2020, 450),
                        new Book("Английский", 2007, 290),
                        new Book("Музыка", 2019, 230)
                ))
        );

        students.stream()
                .peek(s -> System.out.println(s))
                .flatMap(s -> s.books.stream())
                .sorted((b1, b2) -> Integer.compare(b1.pages, b2.pages))
                .distinct()
                .filter(b -> b.year > 2000)
                .limit(3)
                .findFirst()
                .ifPresentOrElse(
                        book -> System.out.println("Найдена книга: " + book.year),
                        () -> System.out.println("Ничего не найдено")
                );
    }
}