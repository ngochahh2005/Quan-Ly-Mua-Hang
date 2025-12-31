package view;

import dao.MatHangDAO;
import model.MatHang;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MatHangView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField textMaHang, textTenHang, textGiaBan;
    private JComboBox<String> cboNhomHang;
    private JButton buttonThem, buttonSua, buttonLamMoi;
    private MatHangDAO matHangDAO;

    public MatHangView() {
        matHangDAO = new MatHangDAO();
        init();
        loadData();
        setLocationRelativeTo(null);
    }

    private void init() {
        setTitle("Quản lý mặt hàng");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createTitledBorder("Thông tin mặt hàng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelInput.add(new JLabel("Mã mặt hàng:"), gbc);
        gbc.gridx = 1;
        textMaHang = new JTextField(15);
        textMaHang.setEditable(false);
        textMaHang.setBackground(Color.LIGHT_GRAY);
        panelInput.add(textMaHang, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelInput.add(new JLabel("Tên mặt hàng:"), gbc);
        gbc.gridx = 1;
        textTenHang = new JTextField(15);
        panelInput.add(textTenHang, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelInput.add(new JLabel("Nhóm mặt hàng:"), gbc);
        gbc.gridx = 1;
        String[] nhomHang = {"Hàng thời trang", "Hàng tiêu dùng", "Hàng điện máy", "Hàng gia dụng"};
        cboNhomHang = new JComboBox<>(nhomHang);
        panelInput.add(cboNhomHang, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panelInput.add(new JLabel("Giá bán:"), gbc);
        gbc.gridx = 1;
        textGiaBan = new JTextField(15);
        panelInput.add(textGiaBan, gbc);

        JPanel panelButtons = new JPanel(new FlowLayout());
        buttonThem = new JButton("Thêm");
        buttonSua = new JButton("Sửa");
        buttonLamMoi = new JButton("Làm mới");

        buttonThem.setPreferredSize(new Dimension(100, 30));
        buttonSua.setPreferredSize(new Dimension(100, 30));
        buttonLamMoi.setPreferredSize(new Dimension(100, 30));

        panelButtons.add(buttonThem);
        panelButtons.add(buttonSua);
        panelButtons.add(buttonLamMoi);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        panelInput.add(panelButtons, gbc);

        String[] columns = {"Mã mặt hàng", "Tên mặt hàng", "Nhóm mặt hàng", "Giá bán"};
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

        buttonThem.addActionListener(e -> themMatHang());
        buttonSua.addActionListener(e -> suaMatHang());
        buttonLamMoi.addActionListener(e -> lamMoi());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                hienThiThongTin();
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<MatHang> list = matHangDAO.getAllMatHang();
        NumberFormat formatter = NumberFormat.getInstance(new Locale("vi", "VN"));

        for (MatHang mh : list) {
            Object[] row = {
                    mh.getMaMH(),
                    mh.getTenMH(),
                    mh.getNhomMH(),
                    formatter.format(mh.getGiaBan()) + " VNĐ"
            };
            tableModel.addRow(row);
        }
    }

    private void themMatHang() {
        if (!validateInput()) return;

        try {
            MatHang mh = new MatHang();
            mh.setTenMH(textTenHang.getText().trim());
            mh.setNhomMH(cboNhomHang.getSelectedItem().toString());
            mh.setGiaBan(Long.parseLong(textGiaBan.getText().trim()));

            if (matHangDAO.insertMatHang(mh)) {
                JOptionPane.showMessageDialog(this, "Thêm mặt hàng thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm mặt hàng thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaMatHang() {
        if (textMaHang.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn mặt hàng cần sửa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateInput()) return;

        try {
            MatHang mh = new MatHang();
            mh.setMaMH(textMaHang.getText());
            mh.setTenMH(textTenHang.getText().trim());
            mh.setNhomMH(cboNhomHang.getSelectedItem().toString());
            mh.setGiaBan(Long.parseLong(textGiaBan.getText().trim()));

            if (matHangDAO.updateMatHang(mh)) {
                JOptionPane.showMessageDialog(this, "Cập nhật mặt hàng thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật mặt hàng thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hienThiThongTin() {
        int row = table.getSelectedRow();
        if (row != -1) {
            textMaHang.setText(table.getValueAt(row, 0).toString());
            textTenHang.setText(table.getValueAt(row, 1).toString());
            cboNhomHang.setSelectedItem(table.getValueAt(row, 2).toString());
            String giaBan = table.getValueAt(row, 3).toString().replace(" VNĐ", "").replace(",", "").replace(".", "");
            textGiaBan.setText(giaBan);
        }
    }

    private void lamMoi() {
        textMaHang.setText("");
        textTenHang.setText("");
        cboNhomHang.setSelectedIndex(0);
        textGiaBan.setText("");
        table.clearSelection();
    }

    private boolean validateInput() {
        if (textTenHang.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên hàng!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textTenHang.requestFocus();
            return false;
        }

        if (textGiaBan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập giá bán!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textGiaBan.requestFocus();
            return false;
        }

        try {
            long giaBan = Long.parseLong(textGiaBan.getText().trim());
            if (giaBan <= 0) {
                JOptionPane.showMessageDialog(this, "Giá bán phải lớn hơn 0!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                textGiaBan.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá bán phải là số!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            textGiaBan.requestFocus();
            return false;
        }

        return true;
    }
}