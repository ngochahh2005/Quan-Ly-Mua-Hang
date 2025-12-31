package model;

public class DanhSachMuaHang {
    private int maKH;
    private String tenKH;
    private int maMH;
    private String tenMH;
    private int soLuong;
    private long giaBan;
    private long thanhTien;

    public DanhSachMuaHang() {}

    public DanhSachMuaHang(int maKH, String tenKH, int maMH, String tenMH, int soLuong, long giaBan, long thanhTien) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.maMH = maMH;
        this.tenMH = tenMH;
        this.soLuong = soLuong;
        this.giaBan = giaBan;
        this.thanhTien = thanhTien;
    }

    public int getMaKH() {
        return maKH;
    }

    public void setMaKH(int maKH) {
        this.maKH = maKH;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public int getMaMH() {
        return maMH;
    }

    public void setMaMH(int maMH) {
        this.maMH = maMH;
    }

    public String getTenMH() {
        return tenMH;
    }

    public void setTenMH(String tenMH) {
        this.tenMH = tenMH;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public long getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(long giaBan) {
        this.giaBan = giaBan;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(long thanhTien) {
        this.thanhTien = thanhTien;
    }
}
