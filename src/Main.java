public class Main {
    public static void main(String[] args) {

        Author author = new Author("Эдгар", "По", 10);

        Book book = new Book("Учеба на Нетологии", 2026, author, 100);

        System.out.println("Большая ли книга? " + (book.isBig() ? "Да" : "Нет"));
        System.out.println("Содержит ли слово \"Учеба\"? " + (book.matches("Учеба") ? "Да" : "Нет"));
        System.out.println("Содержит ли слово \"Рогалик\"? " + (book.matches("Рогалик") ? "Да" : "Нет"));
        System.out.println("Содержит ли слово \"По\"? " + (book.matches("По") ? "Да" : "Нет"));
        System.out.println("Цена: " + "₽" + book.estimatePrice());
    }
}
