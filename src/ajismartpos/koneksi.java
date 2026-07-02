package ajismartpos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {

    private static Connection koneksi;

    public static Connection getConnection() {

        if (koneksi == null) {

            try {

                String url = "jdbc:mysql://localhost:3306/ajismartpos";
                String user = "root";
                String password = "123456"; // sesuaikan password MySQL kamu

                Class.forName("com.mysql.jdbc.Driver");

                koneksi = DriverManager.getConnection(url, user, password);

                System.out.println("==================================");
                System.out.println("Database AJISMARTPOS Berhasil Terhubung");
                System.out.println("==================================");

            } catch (ClassNotFoundException e) {

                JOptionPane.showMessageDialog(null,
                        "Driver MySQL tidak ditemukan!\n" + e.getMessage());

            } catch (SQLException e) {

                JOptionPane.showMessageDialog(null,
                        "Koneksi Database Gagal!\n" + e.getMessage());

            }

        }

        return koneksi;

    }

}