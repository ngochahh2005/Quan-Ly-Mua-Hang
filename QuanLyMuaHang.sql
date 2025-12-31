DROP DATABASE IF EXISTS QuanLyMuaHang;
CREATE DATABASE IF NOT EXISTS QuanLyMuaHang;
USE QuanLyMuaHang;

CREATE TABLE MatHang (
    MaMH INT(4) AUTO_INCREMENT PRIMARY KEY,
    TenMH VARCHAR(100) NOT NULL,
    NhomMH ENUM('Hàng thời trang', 'Hàng tiêu dùng', 'Hàng điện máy', 'Hàng gia dụng') NOT NULL,
    GiaBan BIGINT NOT NULL CHECK (GiaBan > 0)
);

CREATE TABLE KhachHang (
    MaKH INT(5) AUTO_INCREMENT PRIMARY KEY,
    TenKH VARCHAR(100) NOT NULL,
    SDT VARCHAR(15) NOT NULL UNIQUE,
    TienCo BIGINT NOT NULL CHECK (TienCo >= 0)
);

CREATE TABLE DanhSachMuaHang (
    MaKH INT(5),
    MaMH INT(4),
    SoLuong INT NOT NULL CHECK (SoLuong > 0),
    ThanhTien BIGINT NOT NULL,
    PRIMARY KEY (MaKH, MaMH),
    FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH) ON DELETE CASCADE,
    FOREIGN KEY (MaMH) REFERENCES MatHang(MaMH) ON DELETE CASCADE
);

INSERT INTO MatHang (TenMH, NhomMH, GiaBan) VALUES
('Áo sơ mi nam', 'Hàng thời trang', 250000),
('Quần jean nữ', 'Hàng thời trang', 350000),
('Tivi Samsung 43 inch', 'Hàng điện máy', 8500000),
('Tủ lạnh LG 200L', 'Hàng điện máy', 6500000),
('Bột giặt OMO 3kg', 'Hàng tiêu dùng', 120000),
('Nồi cơm điện Sunhouse', 'Hàng gia dụng', 890000);

INSERT INTO KhachHang (TenKH, SDT, TienCo) VALUES
('Nguyễn Văn An', '0912345678', 5000000),
('Trần Thị Bình', '0987654321', 15000000),
('Lê Hoàng Cường', '0901234567', 3000000),
('Phạm Thị Dung', '0934567890', 8000000);