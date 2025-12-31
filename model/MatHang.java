package model;

public class MatHang {
    private String maMH;
    private String tenMH;
    private String nhomMH;
    private long giaBan;

    public MatHang() {}

    public MatHang(int maMH, String tenMH, String nhomMH, long giaBan) {
        this.maMH = String.format("%04d", maMH);
        this.tenMH = tenMH;
        this.nhomMH = nhomMH;
        this.giaBan = giaBan;
    }

    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    public String getTenMH() {
        return tenMH;
    }

    public void setTenMH(String tenMH) {
        this.tenMH = tenMH;
    }

    public String getNhomMH() {
        return nhomMH;
    }

    public void setNhomMH(String nhomMH) {
        this.nhomMH = nhomMH;
    }

    public long getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(long giaBan) {
        this.giaBan = giaBan;
    }
}

