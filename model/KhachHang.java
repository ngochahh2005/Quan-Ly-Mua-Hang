package model;

public class KhachHang {
    private String maKH;
    private String tenKH;
    private String SDT;
    private long tienCo;

    public KhachHang() {}

    public KhachHang(int maKH, String tenKH, String SDT, long tienCo) {
        this.maKH = String.format("%05d", maKH);
        this.tenKH = tenKH;
        this.SDT = SDT;
        this.tienCo = tienCo;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public long getTienCo() {
        return tienCo;
    }

    public void setTienCo(long tienCo) {
        this.tienCo = tienCo;
    }
}

