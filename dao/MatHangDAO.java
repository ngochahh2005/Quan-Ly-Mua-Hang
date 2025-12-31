package dao;

import connection.DatabaseConnection;
import model.MatHang;
import java.sql.*;
import java.util.*;

public class MatHangDAO {

    public List<MatHang> getAllMatHang() {
        List<MatHang> list = new ArrayList<>();
        String sql = "SELECT * FROM MatHang ORDER BY MaMH";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                MatHang mh = new MatHang(rs.getInt("MaMH"), rs.getString("TenMH"), rs.getString("NhomMH"), rs.getLong("GiaBan"));
                list.add(mh);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insertMatHang(MatHang mh) {
        String sql = "INSERT INTO MatHang(TenMH, NhomMH, GiaBan) VALUES(?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, mh.getTenMH());
            pstmt.setString(2, mh.getNhomMH());
            pstmt.setLong(3, mh.getGiaBan());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateMatHang(MatHang mh) {
        String sql = "UPDATE MatHang SET TenMH=?, NhomMH=?, GiaBan=? WHERE MaMH=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, mh.getTenMH());
            pstmt.setString(2, mh.getNhomMH());
            pstmt.setLong(3, mh.getGiaBan());
            pstmt.setString(4, mh.getMaMH());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public MatHang getMatHangById(int maHang) {
        String sql = "SELECT * FROM MatHang WHERE MaMH = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, maHang);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new MatHang(rs.getInt("MaMH"), rs.getString("TenMH"), rs.getString("NhomMH"), rs.getLong("GiaBan"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
