package demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Manager {
    public static void main(String[] args) {
        List<Book> list = new ArrayList<>();
        list.add(new Book("B01", "Java", "NVA", "NXB", 2022, 350, 12000));
        list.add(new Book("B02", "C", "NVA", "NXB", 2021, 360, 13000));
        list.add(new Book("B03", "CSDL", "NVA", "NXB", 2019, 370, 14000));
        list.add(new Book("B04", "JS", "NVA", "NXB", 2023, 380, 15000));

        System.out.print("Sách ban đầu");
        display(list);
        System.out.println("Tăng theo tên");
        Collections.sort(list, Comparator.comparing(Book::getName));
        display(list);
        System.out.println("Giarm theo giá tiền");
        Collections.sort(list);
        display(list);
        System.out.println("Tăng theo trang");
        Collections.sort(list, Comparator.comparingInt(Book::getPages));
        display(list);
        System.out.println("Giarm theo năm xuất bản");
        Collections.sort(list, Comparator.comparingInt(Book::getPublishYear).reversed());
        display(list);


    }
    public static void display(List<Book> list){
        for (Book b : list){
            System.out.println(b);
        }
    }
}
