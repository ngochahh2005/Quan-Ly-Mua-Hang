package view;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public Main() {
        init();
        setLocationRelativeTo(null);
    }

    private void init() {
        setTitle("Hệ thống Quản lý Mua Hàng");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        JPanel panelTitle = new JPanel();
        panelTitle.setBackground(new Color(41, 128, 185));
        panelTitle.setPreferredSize(new Dimension(700, 80));
        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ MUA HÀNG");
        lblTitle.setFont(new Font("Britannic", Font.BOLD, 26));
        lblTitle.setForeground(Color.WHITE);
        panelTitle.add(lblTitle);

        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        panelMenu.setBackground(new Color(236, 240, 241));

        JButton buttonMatHang = createStyledButton("Quản lý mặt hàng");
        JButton buttonKhachHang = createStyledButton("Quản lý khách hàng");
        JButton buttonDanhSach = createStyledButton("Quản lý danh sách mua hàng");
        JButton buttonExit = createStyledButton("Thoát");

        buttonExit.setBackground(new Color(231, 76, 60));

        buttonMatHang.addActionListener(e -> {
            MatHangView form = new MatHangView();
            form.setVisible(true);
        });

        buttonKhachHang.addActionListener(e -> {
            KhachHangView form = new KhachHangView();
            form.setVisible(true);
        });

        buttonDanhSach.addActionListener(e -> {
            DanhSachMuaHangView form = new DanhSachMuaHangView();
            form.setVisible(true);
        });

        buttonExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn thoát?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        panelMenu.add(buttonMatHang);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 15)));
        panelMenu.add(buttonKhachHang);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 15)));
        panelMenu.add(buttonDanhSach);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 15)));
        panelMenu.add(buttonExit);

        JPanel panelFooter = new JPanel();
        panelFooter.setBackground(new Color(52, 73, 94));
        panelFooter.setPreferredSize(new Dimension(700, 40));
        JLabel lblFooter = new JLabel("HỆ THỐNG QUẢN LÝ MUA HÀNG");
        lblFooter.setForeground(Color.WHITE);
        lblFooter.setFont(new Font("Britannic", Font.PLAIN, 12));
        panelFooter.add(lblFooter);

        add(panelTitle, BorderLayout.NORTH);
        add(panelMenu, BorderLayout.CENTER);
        add(panelFooter, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2.setColor(new Color(21, 87, 153));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(41, 128, 185));
                } else {
                    g2.setColor(getBackground());
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                g2.setColor(new Color(41, 128, 185));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setText(text);
        button.setFont(new Font("Britannic", Font.BOLD, 18));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(52, 152, 219));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(500, 50));
        button.setMaximumSize(new Dimension(500, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.setVisible(true);
        });
    }
}