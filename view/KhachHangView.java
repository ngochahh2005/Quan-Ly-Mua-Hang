package view;

import dao.KhachHangDAO;
import model.KhachHang;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.*;
import java.util.List;

public class KhachHangView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField textMaKH, textHoTen, textSoDT, textTienCo;
    private JButton buttonThem, buttonXoa, buttonLamMoi;
    private KhachHangDAO khachHangDAO;

    public KhachHangView() {
        khachHangDAO = new KhachHangDAO();
        initComponents();
        loadData();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Quản lý Khách hàng");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createTitledBorder("Thông tin Khách hàng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelInput.add(new JLabel("Mã khách hàng:"), gbc);
        gbc.gridx = 1;
        textMaKH = new JTextField(15);
        textMaKH.setEditable(false);
        textMaKH.setBackground(Color.LIGHT_GRAY);
        panelInput.add(textMaKH, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelInput.add(new JLabel("Tên khách hàng:"), gbc);
        gbc.gridx = 1;
        textHoTen = new JTextField(15);
        panelInput.add(textHoTen, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelInput.add(new JLabel("Số điện thoại:"), gbc);
        gbc.gridx = 1;
        textSoDT = new JTextField(15);
        panelInput.add(textSoDT, gbc);

        
        gbc.gridx = 0; gbc.gridy = 3;
        panelInput.add(new JLabel("Tiền có:"), gbc);
        gbc.gridx = 1;
        textTienCo = new JTextField(15);
        panelInput.add(textTienCo, gbc);

        JPanel panelButtons = new JPanel(new FlowLayout());
        buttonThem = new JButton("Thêm");
        buttonXoa = new JButton("Xóa");
        buttonLamMoi = new JButton("Làm mới");

        buttonThem.setPreferredSize(new Dimension(100, 30));
        buttonXoa.setPreferredSize(new Dimension(100, 30));
        buttonLamMoi.setPreferredSize(new Dimension(100, 30));

        panelButtons.add(buttonThem);
        panelButtons.add(buttonXoa);
        panelButtons.add(buttonLamMoi);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        panelInput.add(panelButtons, gbc);

        String[] columns = {"Mã khách hàng", "Tên khách hàng", "Số điện thoại", "Tiền có"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        add(panelInput, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        buttonThem.addActionListener(e -> themKhachHang());
        buttonXoa.addActionListener(e -> xoaKhachHang());
        buttonLamMoi.addActionListener(e -> lamMoi());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                hienThiThongTin();
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<KhachHang> list = khachHangDAO.getAllKhachHang();
        NumberFormat formatter = NumberFormat.getInstance(new Locale("vi", "VN"));

        for (KhachHang kh : list) {
            Object[] row = { kh.getMaKH(), kh.getTenKH(), kh.getSDT(), formatter.format(kh.getTienCo()) + " VNĐ"};
            tableModel.addRow(row);
        }
    }

    private void themKhachHang() {
        if (!validateInput()) return;

        try {
            KhachHang kh = new KhachHang();
            kh.setTenKH(textHoTen.getText().trim());
            kh.setSDT(textSoDT.getText().trim());
            kh.setTienCo(Long.parseLong(textTienCo.getText().trim()));

            if (khachHangDAO.isSDTExists(kh.getSDT())) {
                JOptionPane.showMessageDialog(this, "Số điện thoại đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (khachHangDAO.insertKhachHang(kh)) {
                JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm khách hàng thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaKhachHang() {
        if (textMaKH.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa khách hàng này?\n(Các đơn hàng liên quan cũng sẽ bị xóa)",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int maKH = Integer.parseInt(textMaKH.getText());
                if (khachHangDAO.deleteKhachHang(maKH)) {
                    JOptionPane.showMessageDialog(this, "Xóa khách hàng thành công!");
                    loadData();
                    lamMoi();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa khách hàng thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hienThiThongTin() {
        int row = table.getSelectedRow();
        if (row != -1) {
            textMaKH.setText(table.getValueAt(row, 0).toString());
            textHoTen.setText(table.getValueAt(row, 1).toString());
            textSoDT.setText(table.getValueAt(row, 2).toString());
            String tienCo = table.getValueAt(row, 3).toString().replace(" VNĐ", "").replace(",", "").replace(".", "");
            textTienCo.setText(tienCo);
        }
    }

    private void lamMoi() {
        textMaKH.setText("");
        textHoTen.setText("");
        textSoDT.setText("");
        textTienCo.setText("");
        table.clearSelection();
    }

    private boolean validateInput() {
        if (textHoTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập họ tên!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textHoTen.requestFocus();
            return false;
        }

        if (textSoDT.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textSoDT.requestFocus();
            return false;
        }

        String soDT = textSoDT.getText().trim();
        if (!soDT.matches("^0\\d{9}$")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không hợp lệ! (Phải có 10 chữ số và bắt đầu bằng 0)", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textSoDT.requestFocus();
            return false;
        }

        if (textTienCo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tiền có!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textTienCo.requestFocus();
            return false;
        }

        try {
            double tienCo = Double.parseDouble(textTienCo.getText().trim());
            if (tienCo < 0) {
                JOptionPane.showMessageDialog(this, "Tiền có phải lớn hơn hoặc bằng 0!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                textTienCo.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Tiền có phải là số!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textTienCo.requestFocus();
            return false;
        }

        return true;
    }
}