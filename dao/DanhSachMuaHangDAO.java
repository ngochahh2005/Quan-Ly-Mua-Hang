package dao;

import connection.DatabaseConnection;
import model.DanhSachMuaHang;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DanhSachMuaHangDAO {
    public List<DanhSachMuaHang> getAllDanhSachMuaHang() {
        List<DanhSachMuaHang> list = new ArrayList<>();
        String sql = "SELECT ds.MaKH, kh.TenKH, ds.MaMH, mh.TenMH, ds.SoLuong, "
                    + "mh.GiaBan, ds.soLuong * mh.GiaBan AS ThanhTien "
                    + "FROM DanhSachMuaHang ds "
                    + "JOIN KhachHang kh ON ds.MaKH = kh.MaKH "
                    + "JOIN MatHang mh ON ds.MaMH = mh.MaMH";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement state = connection.createStatement();
             ResultSet rs = state.executeQuery(sql)) {

            while (rs.next()) {
                DanhSachMuaHang ds = new DanhSachMuaHang(rs.getInt("MaKH"), rs.getString("TenKH"), rs.getInt("MaMH"), rs.getString("TenMH"), rs.getInt("SoLuong"), rs.getLong("GiaBan"), rs.getLong("ThanhTien"));
                list.add(ds);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insertDanhSachMuaHang(int maKH, int maMH, int soLuong) {
        if (isExists(maKH, maMH)) {
            return false;
        }

        String sql = "INSERT INTO DanhSachMuaHang(MaKH, MaMH, SoLuong, ThanhTien) "
                    + "VALUES(?, ?, ?, (SELECT GiaBan * ? FROM MatHang WHERE MaMH = ?))";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement pstate = connection.prepareStatement(sql)) {
            pstate.setInt(1, maKH);
            pstate.setInt(2, maMH);
            pstate.setInt(3, soLuong);
            pstate.setInt(4, soLuong);
            pstate.setInt(5, maMH);

            return pstate.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public long getTongTienKH(int maKH) {
        String sql = "SELECT COALESCE(SUM(ThanhTien), 0) AS Tong "
                    + "FROM DanhSachMuaHang WHERE MaKH = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, maKH);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("Tong");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }


    public boolean isExists(int maKH, int maMH) {
        String sql = "SELECT COUNT(*) FROM DanhSachMuaHang WHERE MaKH = ? AND MaMH = ?";

        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement pstate = connection.prepareStatement(sql)) {
            pstate.setInt(1, maKH);
            pstate.setInt(2, maMH);
            ResultSet rs = pstate.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<DanhSachMuaHang> sortedByTenKH() {
        List<DanhSachMuaHang> list = new ArrayList<>();
        String sql = "SELECT ds.MaKH, kh.TenKH, ds.MaMH, mh.TenMH, ds.SoLuong, "
                    + "mh.GiaBan, ds.ThanhTien "
                    + "FROM DanhSachMuaHang ds "
                    + "JOIN KhachHang kh ON ds.MaKH = kh.MaKH "
                    + "JOIN MatHang mh ON ds.MaMH = mh.MaMH "
                    + "ORDER BY "
                    + "SUBSTRING_INDEX(kh.TenKH, ' ', -1), "
                    + "SUBSTRING_INDEX(kh.TenKH, ' ',  1), "
                    + "kh.TenKH";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement state = connection.createStatement();
             ResultSet rs = state.executeQuery(sql)) {

            while (rs.next()) {
                DanhSachMuaHang ds = new DanhSachMuaHang(rs.getInt("MaKH"), rs.getString("TenKH"), rs.getInt("MaMH"), rs.getString("TenMH"), rs.getInt("SoLuong"), rs.getLong("GiaBan"), rs.getLong("ThanhTien"));
                list.add(ds);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DanhSachMuaHang> sortedBySoLuong() {
        List<DanhSachMuaHang> list = new ArrayList<>();
        String sql = "SELECT ds.MaKH, kh.TenKH, ds.MaMH, mh.TenMH, ds.SoLuong, " + "mh.GiaBan, ds.ThanhTien "
                    + "FROM DanhSachMuaHang ds " + "JOIN KhachHang kh ON ds.MaKH = kh.MaKH "
                    + "JOIN MatHang mh ON ds.MaMH = mh.MaMH " + "ORDER BY ds.SoLuong DESC";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement state = connection.createStatement();
             ResultSet rs = state.executeQuery(sql)) {

            while (rs.next()) {
                DanhSachMuaHang ds = new DanhSachMuaHang(rs.getInt("MaKH"), rs.getString("TenKH"), rs.getInt("MaMH"), rs.getString("TenMH"), rs.getInt("SoLuong"), rs.getLong("GiaBan"), rs.getLong("ThanhTien"));
                list.add(ds);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Object[]> thongKe() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT mh.MaMH, mh.TenMH, SUM(ds.SoLuong) as TongSoLuong " + "FROM DanhSachMuaHang ds " + "JOIN MatHang mh ON ds.MaMH = mh.MaMH " + "GROUP BY mh.MaMH, mh.TenMH " + "ORDER BY TongSoLuong DESC";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement state = connection.createStatement();
             ResultSet rs = state.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {String.format("%04d", rs.getInt("MaMH")), rs.getString("TenMH"), rs.getInt("TongSoLuong")};
                list.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}