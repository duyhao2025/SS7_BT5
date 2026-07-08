package org.example;
public class Main {

    public static void main(String[] args) {

        // Tạo mảng chứa 3 đối tượng Book
        Book[] books = new Book[3];

        // Duyệt mảng, tạo đối tượng và gán dữ liệu
        for (int i = 0; i < books.length; i++) {
            books[i] = new Book();

            books[i].bookId = "B00" + (i + 1);
            books[i].bookName = "Sách " + (i + 1);
            books[i].price = (i + 1) * 50000;

            // In thông tin ngay sau khi gán dữ liệu
            books[i].displayInfo();
        }
    }
}