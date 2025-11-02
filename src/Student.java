class Student {
    String name;
    java.util.List<Book> books;

    Student(String n, java.util.List<Book> b) {
        name = n;
        books = b;
    }

    public String toString() {
        return "Студент " + name;
    }
}