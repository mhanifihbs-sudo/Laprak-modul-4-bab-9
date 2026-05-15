import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PendaftaranMahasiswa extends JFrame {

    // Komponen Form
    private JTextField txtNama, txtTglLahir, txtNoPendaftaran, txtNoTelp, txtEmail;
    private JTextArea txtAlamat;
    private JButton btnSubmit;

    public PendaftaranMahasiswa() {
        // Pengaturan Frame Utama
        setTitle("Form Daftar Ulang Mahasiswa Baru");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel Header (Agar tampilan lebih kreatif)
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel lblHeader = new JLabel("DAFTAR ULANG MAHASISWA");
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setFont(new Font("SansSerif", Font.BOLD, 18));
        headerPanel.add(lblHeader);
        add(headerPanel, BorderLayout.NORTH);

        // Panel Form (Menggunakan GridBagLayout agar presisi)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label dan TextField
        addFormField(formPanel, "Nama Lengkap:", txtNama = new JTextField(20), gbc, 0);
        addFormField(formPanel, "Tanggal Lahir:", txtTglLahir = new JTextField(20), gbc, 1);
        addFormField(formPanel, "Nomor Pendaftaran:", txtNoPendaftaran = new JTextField(20), gbc, 2);
        addFormField(formPanel, "No. Telp:", txtNoTelp = new JTextField(20), gbc, 3);
        
        // Alamat (JTextArea)
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Alamat:"), gbc);
        txtAlamat = new JTextArea(4, 20);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat);
        gbc.gridx = 1;
        formPanel.add(scrollAlamat, gbc);

        addFormField(formPanel, "E-mail:", txtEmail = new JTextField(20), gbc, 5);

        add(formPanel, BorderLayout.CENTER);

        // Panel Bawah untuk Tombol
        JPanel footerPanel = new JPanel();
        btnSubmit = new JButton("Submit");
        btnSubmit.setBackground(new Color(60, 179, 113));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFocusPainted(false);
        footerPanel.add(btnSubmit);
        add(footerPanel, BorderLayout.SOUTH);

        // Event Handling
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesSubmit();
            }
        });
    }

    // Helper untuk menambah field dengan cepat
    private void addFormField(JPanel panel, String label, JTextField field, GridBagConstraints gbc, int row) {
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void prosesSubmit() {
        // 1. Validasi: Cek apakah ada kolom yang kosong
        if (txtNama.getText().isEmpty() || txtTglLahir.getText().isEmpty() || 
            txtNoPendaftaran.getText().isEmpty() || txtNoTelp.getText().isEmpty() || 
            txtAlamat.getText().isEmpty() || txtEmail.getText().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Panel Konfirmasi
        int choice = JOptionPane.showConfirmDialog(this, 
                "Apakah anda yakin data yang Anda isi sudah benar?", 
                "Konfirmasi Data", 
                JOptionPane.OK_CANCEL_OPTION);

        if (choice == JOptionPane.OK_OPTION) {
            // 3. Tampilkan Jendela Baru jika memilih OK
            tampilkanData();
            this.dispose(); // Menutup form input
        }
    }

    private void tampilkanData() {
        JFrame resultFrame = new JFrame("Data Mahasiswa");
        resultFrame.setSize(400, 400);
        resultFrame.setLocationRelativeTo(null);
        resultFrame.setLayout(new BorderLayout(10, 10));

        JTextArea areaData = new JTextArea();
        areaData.setEditable(false);
        areaData.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaData.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String hasil = "             DATA MAHASISWA\n" +
                       "------------------------------------------\n" +
                       "Nama              : " + txtNama.getText() + "\n" +
                       "Tanggal Lahir     : " + txtTglLahir.getText() + "\n" +
                       "No. Pendaftaran   : " + txtNoPendaftaran.getText() + "\n" +
                       "No. Telp          : " + txtNoTelp.getText() + "\n" +
                       "Alamat            : " + txtAlamat.getText() + "\n" +
                       "E-mail            : " + txtEmail.getText() + "\n" +
                       "------------------------------------------";

        areaData.setText(hasil);
        resultFrame.add(new JLabel("Hasil Input Data", SwingConstants.CENTER), BorderLayout.NORTH);
        resultFrame.add(areaData, BorderLayout.CENTER);
        
        resultFrame.setVisible(true);
    }

    public static void main(String[] args) {
        // Menjalankan di Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            new PendaftaranMahasiswa().setVisible(true);
        });
    }
}