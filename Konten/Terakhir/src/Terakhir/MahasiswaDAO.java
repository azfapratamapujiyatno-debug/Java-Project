package Terakhir;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MahasiswaDAO {
    public void update(Mahasiswa m) {
        String sql = "UPDATE mahasiswa SET nama = ?, kelas = ?, nohp = ? WHERE nim = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getNama());
            ps.setString(2, m.getKelas());
            ps.setString(3, m.getNohp());
            ps.setString(4, m.getNim()); // WHERE nim = ?

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void hapus(String nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Mahasiswa> cari(String keyword) {
        List<Mahasiswa> hasil = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa " +
                     "WHERE nim LIKE ? OR nama LIKE ? OR kelas LIKE ? OR nohp LIKE ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String kw = "%" + keyword + "%";
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, kw);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Mahasiswa mhs = new Mahasiswa(
                        rs.getString("nim"),
                        rs.getString("nama"),
                        rs.getString("kelas"),
                        rs.getString("nohp")
                    );
                    hasil.add(mhs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return hasil;
    }
}
