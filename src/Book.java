class Book {
    String name;
    int year;
    int pages;

    Book(String n, int y, int p) {
        name = n;
        year = y;
        pages = p;
    }

    public String toString() {
        return name + " (" + year + ")";
    }
}