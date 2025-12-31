package view;

import dao.*;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class DanhSachMuaHangView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cboKhachHang, cboMatHang, cboSapXep;
    private JTextField textSoLuong;
    private JButton buttonThem, buttonLamMoi, buttonThongKe;
    private DanhSachMuaHangDAO danhSachDAO;
    private KhachHangDAO khachHangDAO;
    private MatHangDAO matHangDAO;

    public DanhSachMuaHangView() {
        danhSachDAO = new DanhSachMuaHangDAO();
        khachHangDAO = new KhachHangDAO();
        matHangDAO = new MatHangDAO();
        init();
        loadData();
        setLocationRelativeTo(null);
    }

    private void init() {
        setTitle("Quản lý Danh sách Mua hàng");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createTitledBorder("Thông tin Mua hàng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelInput.add(new JLabel("Khách hàng:"), gbc);
        gbc.gridx = 1;
        cboKhachHang = new JComboBox<>();
        cboKhachHang.setPreferredSize(new Dimension(200, 25));
        panelInput.add(cboKhachHang, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelInput.add(new JLabel("Mặt hàng:"), gbc);
        gbc.gridx = 1;
        cboMatHang = new JComboBox<>();
        cboMatHang.setPreferredSize(new Dimension(200, 25));
        panelInput.add(cboMatHang, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelInput.add(new JLabel("Số lượng:"), gbc);
        gbc.gridx = 1;
        textSoLuong = new JTextField(15);
        panelInput.add(textSoLuong, gbc);

        JPanel panelButtons = new JPanel(new FlowLayout());
        buttonThem = new JButton("Thêm");
        buttonLamMoi = new JButton("Làm mới");

        buttonThem.setPreferredSize(new Dimension(100, 30));
        buttonLamMoi.setPreferredSize(new Dimension(100, 30));

        panelButtons.add(buttonThem);
        panelButtons.add(buttonLamMoi);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelInput.add(panelButtons, gbc);

        JPanel panelControl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelControl.setBorder(BorderFactory.createTitledBorder("Sắp xếp và thống kê"));

        panelControl.add(new JLabel("Sắp xếp theo:"));
        String[] sapXepOptions = {"Mặc định", "Tên khách hàng (Tên→Họ→Đệm)", "Số lượng hàng mua"};
        cboSapXep = new JComboBox<>(sapXepOptions);
        cboSapXep.setPreferredSize(new Dimension(200, 25));
        panelControl.add(cboSapXep);

        buttonThongKe = new JButton("Thống kê theo mặt hàng");
        buttonThongKe.setPreferredSize(new Dimension(200, 30));
        panelControl.add(buttonThongKe);

        String[] columns = {"Mã khách hàng", "Tên khách hàng", "Mã mặt hàng", "Tên mặt hàng", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.add(panelInput, BorderLayout.NORTH);
        panelTop.add(panelControl, BorderLayout.CENTER);

        add(panelTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadKhachHang();
        loadMatHang();

        buttonThem.addActionListener(e -> themDanhSach());
        buttonLamMoi.addActionListener(e -> lamMoi());
        buttonThongKe.addActionListener(e -> hienThiThongKe());

        cboSapXep.addActionListener(e -> sapXepDuLieu());
    }

    private void loadKhachHang() {
        cboKhachHang.removeAllItems();
        List<KhachHang> list = khachHangDAO.getAllKhachHang();
        for (KhachHang kh : list) {
            cboKhachHang.addItem(kh.getMaKH() + " - " + kh.getTenKH());
        }
    }

    private void loadMatHang() {
        cboMatHang.removeAllItems();
        List<MatHang> list = matHangDAO.getAllMatHang();
        for (MatHang mh : list) {
            cboMatHang.addItem(mh.getMaMH() + " - " + mh.getTenMH());
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<DanhSachMuaHang> list = danhSachDAO.getAllDanhSachMuaHang();
        hienThiDanhSach(list);
    }

    private void hienThiDanhSach(List<DanhSachMuaHang> list) {
        tableModel.setRowCount(0);
        NumberFormat formatter = NumberFormat.getInstance(new Locale("vi", "VN"));

        for (DanhSachMuaHang ds : list) {
            Object[] row = { String.format("%05d", ds.getMaKH()), ds.getTenKH(), String.format("%04d", ds.getMaMH()), ds.getTenMH(), ds.getSoLuong(), formatter.format(ds.getGiaBan()) + " VNĐ", formatter.format(ds.getThanhTien()) + " VNĐ"};
            tableModel.addRow(row);
        }
    }

    private void themDanhSach() {
        if (!validateInput()) return;

        try {
            String selectedKH = cboKhachHang.getSelectedItem().toString();
            int maKH = Integer.parseInt(selectedKH.split(" - ")[0]);

            String selectedMH = cboMatHang.getSelectedItem().toString();
            int maMH = Integer.parseInt(selectedMH.split(" - ")[0]);

            int soLuong = Integer.parseInt(textSoLuong.getText().trim());

            if (danhSachDAO.isExists(maKH, maMH)) {
                JOptionPane.showMessageDialog(this, "Khách hàng này đã mua mặt hàng này rồi!\nMỗi khách hàng chỉ có thể mua một mặt hàng một lần.", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            KhachHang kh = khachHangDAO.getKhachHangById(maKH);
            MatHang mh = matHangDAO.getMatHangById(maMH);
            long thanhTienMoi = (long) soLuong * mh.getGiaBan();
            long tongDaMua = danhSachDAO.getTongTienKH(maKH);
            long tienCo = kh.getTienCo();

            if (tongDaMua + thanhTienMoi > tienCo) {
                NumberFormat fmt = NumberFormat.getInstance(new Locale("vi", "VN"));
                JOptionPane.showMessageDialog(this, "Tổng tiền mua (" + fmt.format(tongDaMua + thanhTienMoi) + ") vượt quá số tiền khách đang có (" + fmt.format(tienCo) + ").", "Không đủ tiền", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (danhSachDAO.insertDanhSachMuaHang(maKH, maMH, soLuong)) {
                JOptionPane.showMessageDialog(this, "Thêm danh sách mua hàng thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm danh sách mua hàng thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sapXepDuLieu() {
        int selectedIndex = cboSapXep.getSelectedIndex();
        List<DanhSachMuaHang> list;

        switch (selectedIndex) {
            case 1:
                list = danhSachDAO.sortedByTenKH();
                hienThiDanhSach(list);
                break;
            case 2:
                list = danhSachDAO.sortedBySoLuong();
                hienThiDanhSach(list);
                break;
            default:
                loadData();
                break;
        }
    }

    private void hienThiThongKe() {
        JFrame frameThongKe = new JFrame("Thống kê số lượng theo mặt hàng");
        frameThongKe.setSize(600, 400);
        frameThongKe.setLocationRelativeTo(this);

        String[] columns = {"Mã mặt hàng", "Tên mặt hàng", "Tổng số lượng đã bán"};
        DefaultTableModel modelThongKe = new DefaultTableModel(columns, 0);
        JTable tableThongKe = new JTable(modelThongKe);

        List<Object[]> list = danhSachDAO.thongKe();
        for (Object[] row : list) {
            modelThongKe.addRow(row);
        }

        JScrollPane scrollPane = new JScrollPane(tableThongKe);
        frameThongKe.add(scrollPane);
        frameThongKe.setVisible(true);
    }

    private void lamMoi() {
        if (cboKhachHang.getItemCount() > 0) cboKhachHang.setSelectedIndex(0);
        if (cboMatHang.getItemCount() > 0) cboMatHang.setSelectedIndex(0);
        textSoLuong.setText("");
        cboSapXep.setSelectedIndex(0);
    }

    private boolean validateInput() {
        if (cboKhachHang.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (cboMatHang.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn mặt hàng!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (textSoLuong.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số lượng!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textSoLuong.requestFocus();
            return false;
        }

        try {
            int soLuong = Integer.parseInt(textSoLuong.getText().trim());
            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                textSoLuong.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textSoLuong.requestFocus();
            return false;
        }

        return true;
    }
}
