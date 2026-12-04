package view;

import model.Book;
import service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookManageFrame extends JFrame {
    private final BookService service = new BookService();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtId, txtName, txtAuthor, txtPrice;

    public BookManageFrame() {
        setTitle("图书管理系统");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(2, 8, 4, 4));
        inputPanel.add(new JLabel("编号"));
        txtId = new JTextField();
        inputPanel.add(txtId);
        inputPanel.add(new JLabel("书名"));
        txtName = new JTextField();
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("作者"));
        txtAuthor = new JTextField();
        inputPanel.add(txtAuthor);
        inputPanel.add(new JLabel("价格"));
        txtPrice = new JTextField();
        inputPanel.add(txtPrice);

        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("新增");
        JButton btnDel = new JButton("删除");
        JButton btnUpdate = new JButton("修改");
        JButton btnSearch = new JButton("查询");
        JButton btnRefresh = new JButton("刷新");
        btnPanel.add(btnAdd);
        btnPanel.add(btnDel);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnSearch);
        btnPanel.add(btnRefresh);

        String[] column = {"编号", "书名", "作者", "价格"};
        tableModel = new DefaultTableModel(column, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        loadTableData();

        btnAdd.addActionListener(e -> addBook());
        btnDel.addActionListener(e -> delBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnSearch.addActionListener(e -> searchBook());
        btnRefresh.addActionListener(e -> loadTableData());
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<Book> list = service.loadBookList();
        for (Book b : list) {
            tableModel.addRow(new Object[]{b.getId(), b.getName(), b.getAuthor(), b.getPrice()});
        }
    }

    private void addBook() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String author = txtAuthor.getText().trim();
        String price = txtPrice.getText().trim();
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "编号、书名不能为空");
            return;
        }
        List<Book> list = service.loadBookList();
        if (service.findById(list, id) != null) {
            JOptionPane.showMessageDialog(this, "该编号图书已存在");
            return;
        }
        list.add(new Book(id, name, author, price));
        service.saveAll(list);
        loadTableData();
        clearInput();
    }

    private void delBook() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请选中一行");
            return;
        }
        String id = tableModel.getValueAt(row, 0).toString();
        List<Book> list = service.loadBookList();
        Book target = service.findById(list, id);
        list.remove(target);
        service.saveAll(list);
        loadTableData();
    }

    private void updateBook() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请选中一行");
            return;
        }
        String id = tableModel.getValueAt(row, 0).toString();
        String name = txtName.getText().trim();
        String author = txtAuthor.getText().trim();
        String price = txtPrice.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "书名不能为空");
            return;
        }
        List<Book> list = service.loadBookList();
        Book b = service.findById(list, id);
        b.setName(name);
        b.setAuthor(author);
        b.setPrice(price);
        service.saveAll(list);
        loadTableData();
        clearInput();
    }

    private void searchBook() {
        String key = JOptionPane.showInputDialog("输入图书编号查询");
        if (key == null || key.trim().isEmpty()) return;
        List<Book> list = service.loadBookList();
        Book res = service.findById(list, key.trim());
        tableModel.setRowCount(0);
        if (res != null) {
            tableModel.addRow(new Object[]{res.getId(), res.getName(), res.getAuthor(), res.getPrice()});
        } else {
            JOptionPane.showMessageDialog(this, "未找到");
        }
    }

    private void clearInput() {
        txtId.setText("");
        txtName.setText("");
        txtAuthor.setText("");
        txtPrice.setText("");
    }
}