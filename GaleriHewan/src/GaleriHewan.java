import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.awt.event.*;

public class GaleriHewan extends JFrame {

    // Constructor untuk mengatur seluruh tampilan awal aplikasi.
    public GaleriHewan() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setLayout(new BorderLayout(10, 10));    // Untuk mengatur jarak antar komponen di jendela utama
        setLocationRelativeTo(null);    // Untuk menempatkan jendela di tengah layar
        
        // Untuk mencegah aplikasi langsung tertutup ketika tombol X diklik.
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {

            // Untuk menjalankan konfirmasi ketika tombol X ditekan.
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });

        JPanel panelHewan = new JPanel();   // Untuk membuat panel untuk menampung 3 card hewan

        // Untuk mengatur tiga kartu agar tersusun satu baris dan tiga kolom.
        panelHewan.setLayout(new GridLayout(1, 3, 20, 0));

        // Memasukkan card hewan menggunakan gambar dari folder Gambar.
        panelHewan.add(buatKartuHewan(
            "Anjing", "Guk Guk", "Gambar/Anjing.jpeg"));
        panelHewan.add(buatKartuHewan(
            "Kucing", "Meow Meow", "Gambar/Kucing.jpeg"));
        panelHewan.add(buatKartuHewan(
            "Hamster", "Citt Citt", "Gambar/Hamsters.jpg"));

        add(panelHewan, BorderLayout.CENTER);   // Untuk menempatkan seluruh kartu hewan di bagian tengah jendela
        buatMenuBar();  // Untuk memasang menu utama aplikasi
        setVisible(true);   // Untuk menampilkan jendela utama aplikasi
    }
 
    // Method untuk membuat kartu hewan agar tidak perlu menulis kode berulang.
    private JPanel buatKartuHewan(String nama, String suara, String lokasiGambar) {

        JPanel kartu = new JPanel();    // Untuk menampung card hewan dan namanya
        kartu.setLayout(new BorderLayout(5, 5)); 

        // Membuat garis pembatas agar kartu mudah dibedakan.
        kartu.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        File fileGambar = new File(lokasiGambar);   // Untuk memeriksa keberadaan file gambar hewan
        JLabel gambar;

        // Untuk memeriksa keberadaan gambar sebelum ditampilkan.
        if (fileGambar.exists()) {

            // Membaca gambar dari lokasi file yang diberikan.
            ImageIcon icon = new ImageIcon(lokasiGambar);
            Image gambarUkur = icon.getImage().getScaledInstance(
                190, 190, Image.SCALE_SMOOTH );
            gambar = new JLabel(new ImageIcon(gambarUkur)); // Untuk menampilkan gambar hewan

        } else {
            // Untuk menampilkan pesan jika file gambar tidak ditemukan.
            gambar = new JLabel("Gambar tidak ditemukan: " + nama);
        }

        gambar.setHorizontalAlignment(JLabel.CENTER);   // Untuk menempatkan gambar di tengah kartu
        JLabel labelNama = new JLabel(nama + " - " + suara);    // Untuk menampilkan nama hewan dan suaranya
        labelNama.setHorizontalAlignment(JLabel.CENTER);    // Untuk meletakkan nama hewan di tengah card

        labelNama.setFont(new Font("Arial", Font.BOLD, 14));
        gambar.addMouseListener(new MouseAdapter() {

            // Untuk menjalankan perubahan tampilan ketika mouse memasuki gambar.
            @Override
            public void mouseEntered(MouseEvent e) {
                gambar.setBorder(
                    BorderFactory.createLineBorder(Color.BLUE, 2)
                );

                labelNama.setForeground(Color.BLUE);
                labelNama.setText(nama + " - " + suara + "!");
                gambar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            // Untuk mengembalikan tampilan ketika mouse meninggalkan gambar.
            @Override
            public void mouseExited(MouseEvent e) {
                gambar.setBorder(null);

                labelNama.setForeground(Color.BLACK);
                labelNama.setText(nama + " - " + suara);
                gambar.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }

            // Untuk menampilkan sapaan khusus ketika gambar diklik.
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(
                    GaleriHewan.this,
                    nama + " berkata: \"" + suara + "\"",
                    "Sapaan " + nama,
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });


        kartu.add(gambar, BorderLayout.CENTER);
        kartu.add(labelNama, BorderLayout.SOUTH);   // Untuk menempatkan nama hewan di bagian bawah kartu

        return kartu;
    }

    private void buatMenuBar() {

        // Membuat menu bar sebagai wadah menu utama aplikasi.
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu File untuk mengelompokkan perintah aplikasi.
        JMenu menuFile = new JMenu("File");

        // Membuat menu Bantuan untuk menyediakan petunjuk penggunaan.
        JMenu menuBantuan = new JMenu("Bantuan");

        // Membuat item untuk menyapa seluruh hewan sekaligus.
        JMenuItem itemSapa = new JMenuItem("Sapa Semua Hewan");

        // Membuat item untuk menjalankan perintah keluar.
        JMenuItem itemKeluar = new JMenuItem("Keluar");

        // Membuat item untuk menampilkan petunjuk interaksi.
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");

        // Menambahkan item sapaan ke dalam menu File.
        menuFile.add(itemSapa);
        itemSapa.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this, "Semua hewan senang disapa olehmu!!" );
        });

        // Untuk memberikan garis pemisah antara sapaan dan perintah keluar.
        menuFile.addSeparator();

        // Menambahkan item keluar ke dalam menu File.
        menuFile.add(itemKeluar);
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        // Untuk menambahkan langkah-langkah penggunaan ke dalam menu Bantuan.
        menuBantuan.add(itemCaraInteraksi);
        itemCaraInteraksi.addActionListener(e -> {

            // Untuk menampilkan petunjuk penggunaan aplikasi kepada pengguna.
            JOptionPane.showMessageDialog(
                this,
                "1. Arahkan mouse ke gambar untuk melihat efek hover.\n"
                + "2. Klik gambar untuk menyapa hewan.\n"
                + "3. Klik tombol Sapa Mereka untuk menyapa semua hewan.",
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Memasukkan menu File ke dalam menu bar.
        menuBar.add(menuFile);

        // Memasukkan menu Bantuan ke dalam menu bar.
        menuBar.add(menuBantuan);

        // Memasang menu bar pada jendela utama aplikasi.
        setJMenuBar(menuBar);
    }


    private void konfirmasiKeluar() {

        // Meminta keputusan pengguna sebelum aplikasi ditutup.
        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Kamu yakin gamau sapa mereka :( ?",
            "Konfirmasi Keluar",
            JOptionPane.YES_NO_OPTION );

        // Memeriksa apakah pengguna memilih tombol Ya.
        if (pilihan == JOptionPane.YES_OPTION) {

            // Menghentikan aplikasi jika pengguna menyetujui keluar.
            System.exit(0);
        }
    }

    public static void main(String[] args) {

    try {
        UIManager.setLookAndFeel(
            UIManager.getSystemLookAndFeelClassName()
        );
    } catch (Exception e) {
        e.printStackTrace();
    }

        new GaleriHewan();

    }
}
