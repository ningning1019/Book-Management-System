package service;

import model.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private static final String FILE_PATH = "data/book.txt";

    public List<Book> loadBookList() {
        List<Book> list = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] arr = line.split(",");
                if(arr.length == 4){
                    list.add(new Book(arr[0], arr[1], arr[2], arr[3]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void saveAll(List<Book> list) {
        File dir = new File("data");
        if(!dir.exists()) dir.mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Book b : list) {
                pw.println(b.getId() + "," + b.getName() + "," + b.getAuthor() + "," + b.getPrice());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Book findById(List<Book> list, String id) {
        for (Book b : list) {
            if (b.getId().equals(id)) return b;
        }
        return null;
    }
}