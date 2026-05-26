import java.sql.*;
import java.util.Scanner;

public class LibraryService {

    static Connection conn = DBConnection.getConnection();
    static Scanner sc = new Scanner(System.in);

    // ---------------- ADMIN LOGIN ----------------
    public static boolean adminLogin() {
        System.out.print("Username: ");
        String user = sc.next();
        System.out.print("Password: ");
        String pass = sc.next();

        return user.equals("admin") && pass.equals("admin");
    }

    // ---------------- ADD BOOK ----------------
    public static void addBook() throws Exception {
        System.out.print("Title: ");
        String title = sc.next();
        System.out.print("Author: ");
        String author = sc.next();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();

        String sql = "INSERT INTO books(title, author, quantity) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, title);
        ps.setString(2, author);
        ps.setInt(3, qty);
        ps.executeUpdate();

        System.out.println("Book Added!");
    }

    // ---------------- VIEW BOOKS ----------------
    public static void viewBooks() throws Exception {
        String sql = "SELECT * FROM books";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | Qty: " +
                    rs.getInt(4));
        }
    }

    // ---------------- REGISTER STUDENT ----------------
    public static void registerStudent() throws Exception {
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Password: ");
        String pass = sc.next();

        String sql = "INSERT INTO students(name, email, password) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, pass);
        ps.executeUpdate();

        System.out.println("Student Registered!");
    }

    // ---------------- STUDENT LOGIN ----------------
    public static int studentLogin() throws Exception {
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Password: ");
        String pass = sc.next();

        String sql = "SELECT student_id FROM students WHERE email=? AND password=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login Successful!");
            return rs.getInt(1);
        }

        System.out.println("Invalid Credentials!");
        return -1;
    }

    // ---------------- SEARCH BOOK ----------------
    public static void searchBook() throws Exception {
        System.out.print("Enter keyword: ");
        String key = sc.next();

        String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, "%" + key + "%");
        ps.setString(2, "%" + key + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | Qty: " +
                    rs.getInt(4));
        }
    }

    // ---------------- ISSUE BOOK ----------------
    public static void issueBook() throws Exception {

        System.out.print("Student ID: ");
        int sid = sc.nextInt();

        System.out.print("Book ID: ");
        int bid = sc.nextInt();

        String check = "SELECT quantity FROM books WHERE book_id=?";
        PreparedStatement ps1 = conn.prepareStatement(check);
        ps1.setInt(1, bid);
        ResultSet rs = ps1.executeQuery();

        if (rs.next() && rs.getInt(1) > 0) {

            String issue = "INSERT INTO issued_books(student_id, book_id, issue_date) VALUES (?, ?, CURDATE())";
            PreparedStatement ps2 = conn.prepareStatement(issue);
            ps2.setInt(1, sid);
            ps2.setInt(2, bid);
            ps2.executeUpdate();

            String update = "UPDATE books SET quantity = quantity - 1 WHERE book_id=?";
            PreparedStatement ps3 = conn.prepareStatement(update);
            ps3.setInt(1, bid);
            ps3.executeUpdate();

            System.out.println("Book Issued!");

        } else {
            System.out.println("Book Not Available!");
        }
    }

    // ---------------- RETURN BOOK ----------------
    public static void returnBook() throws Exception {

        System.out.print("Issue ID: ");
        int issueId = sc.nextInt();

        String get = "SELECT book_id, issue_date FROM issued_books WHERE issue_id=?";
        PreparedStatement ps1 = conn.prepareStatement(get);
        ps1.setInt(1, issueId);

        ResultSet rs = ps1.executeQuery();

        if (rs.next()) {

            int bookId = rs.getInt(1);
            java.sql.Date issueDate = rs.getDate(2);

            java.sql.Date returnDate = new java.sql.Date(System.currentTimeMillis());

            long days = (returnDate.getTime() - issueDate.getTime()) / (1000 * 60 * 60 * 24);

            if (days > 7) {
                System.out.println("Fine: ₹" + (days - 7) * 10);
            }

            String update = "UPDATE issued_books SET return_date=? WHERE issue_id=?";
            PreparedStatement ps2 = conn.prepareStatement(update);
            ps2.setDate(1, returnDate);
            ps2.setInt(2, issueId);
            ps2.executeUpdate();

            String stock = "UPDATE books SET quantity = quantity + 1 WHERE book_id=?";
            PreparedStatement ps3 = conn.prepareStatement(stock);
            ps3.setInt(1, bookId);
            ps3.executeUpdate();

            System.out.println("Book Returned!");
        }
    }
}