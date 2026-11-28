// Nama     : Farel Yamotaro Hia
// Nim      : 251402069
// Kom      : A
// Tugas    : 3
// Matkul   : PPBOL

// Mengambil komponen Swing untuk membangun antarmuka jendela, menu, dan dialog
import javax.swing.*;
// Mengambil tipe Border agar border normal dan border hover bisa disimpan di variabel
import javax.swing.border.Border;
// Mengambil kelas AWT untuk pengaturan layout, warna, font, kursor, dan gambar
import java.awt.*;
// Mengambil listener event untuk menangani klik tombol, aksi mouse, keyboard, dan penutupan jendela
import java.awt.event.*;
// Mengambil BufferedImage untuk menggambar ikon jendela secara langsung lewat kode
import java.awt.image.BufferedImage;
// Mengambil kelas File untuk mengecek apakah file gambar hewan benar-benar ada di folder project
import java.io.File;

// Ini Class utama mewarisi JFrame agar objek ini langsung bertindak sebagai jendela aplikasi
public class GaleriHewan extends JFrame {

    // Aku inikan Konstruktor dipakai untuk menyiapkan seluruh tampilan dan event saat jendela pertama kali dibuat
    public GaleriHewan() {
        // Mengatur judul jendela sesuai ketentuan soal agar muncul di title bar
        setTitle("Galeri Hewan");
        // Menetapkan ukuran awal jendela 750x480 piksel sesuai spesifikasi
        setSize(750, 480);
        // Menempatkan jendela tepat di tengah layar saat aplikasi dijalankan
        setLocationRelativeTo(null);
        // Mencegah tombol X langsung menutup aplikasi karena kita ingin memunculkan dialog konfirmasi dulu
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menggunakan BorderLayout dengan jarak 10 piksel antar bagian agar komponen tidak saling menempel
        setLayout(new BorderLayout(10, 10));
        // Memasang ikon kustom buatan sendiri pada title bar jendela sebagai improvisasi tampilan
        setIconImage(buatIconJendela());

        // Memasang menu bar yang berisi menu File dan Bantuan ke bagian atas jendela
        setJMenuBar(buatMenuBar());

        // Membuat panel tengah dengan GridLayout 1 baris 3 kolom dan jarak 15 piksel antar kartu
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 15, 0));
        // Memberi latar belakang putih agar sesuai dengan desain antarmuka galeri yang bersih
        panelGaleri.setBackground(Color.WHITE);
        // Memberi ruang kosong (padding) 20 piksel di semua sisi agar kartu tidak mepet ke tepi jendela
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Menambahkan kartu Anjing di kolom kiri memakai method bersama agar kode tidak berulang
        panelGaleri.add(buatKartuHewan(
                "Anjing",
                "dog.jpg",
                "Guk Guk",
                "Guk guk! Ayo main lempar bola!",
                "Anjing dikenal setia dan punya penciuman yang sangat tajam."
        ));

        // Menambahkan kartu Kucing di kolom tengah menggunakan method yang sama dengan data Kucing
        panelGaleri.add(buatKartuHewan(
                "Kucing",
                "cat.jpg",
                "Meow Meow",
                "Meow~ Jangan lupa kasih aku ikan ya!",
                "Kucing bisa tidur hingga 16 jam sehari dan suka tempat yang hangat."
        ));

        // Menambahkan kartu Hamster di kolom kanan menggunakan method yang sama dengan data Hamster
        panelGaleri.add(buatKartuHewan(
                "Hamster",
                "hamster.jpg",
                "Ciittt Cittt",
                "Ciittt! Biji bunga mataharinya mana?",
                "Hamster menyimpan makanan di kantung pipinya sebelum dibawa ke sarang."
        ));

        // Memasang panel berisi tiga kartu hewan ke bagian tengah BorderLayout
        add(panelGaleri, BorderLayout.CENTER);

        // Membuat tombol utama di bagian bawah untuk menyapa ketiga hewan sekaligus
        JButton btnSapa = new JButton("Sapa Mereka!");
        // Mengubah gaya teks tombol menjadi tebal supaya mudah terlihat sebagai tombol aksi utama
        btnSapa.setFont(new Font("SansSerif", Font.BOLD, 13));
        // Mengubah kursor jadi bentuk tangan saat diarahkan ke tombol sebagai penanda bisa diklik
        btnSapa.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Menambahkan tooltip singkat agar pengguna tahu fungsi tombol sebelum mengkliknya
        btnSapa.setToolTipText("Klik untuk mengirim sapaan ke semua hewan sekaligus");
        // Memberi aksi klik pada tombol agar menampilkan dialog sapaan empat baris
        btnSapa.addActionListener(new ActionListener() {
            // Method ini dijalankan otomatis setiap kali tombol Sapa Mereka ditekan
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menyusun pesan sapaan empat baris sesuai tampilan contoh pada soal
                String pesan = "Halo teman-teman kecil!\n"
                        + "Anjing: Guk Guk!\n"
                        + "Kucing: Meow Meow!\n"
                        + "Hamster: Ciittt Cittt!";
                // Menampilkan dialog informasi berjudul Sapaan Terkirim dengan pesan yang sudah disusun
                JOptionPane.showMessageDialog(
                        GaleriHewan.this,
                        pesan,
                        "Sapaan Terkirim",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Meletakkan tombol di bagian bawah BorderLayout agar otomatis membentang selebar jendela
        add(btnSapa, BorderLayout.SOUTH);

        // Menambahkan WindowAdapter agar saat tombol X ditekan, program menjalankan dialog konfirmasi keluar
        addWindowListener(new WindowAdapter() {
            // Override windowClosing supaya kita hanya menulis event penutupan jendela tanpa method lain yang tidak perlu
            @Override
            public void windowClosing(WindowEvent e) {
                // Memanggil method konfirmasi keluar yang sama dengan menu File -> Keluar
                konfirmasiKeluar();
            }
        });
    }

    // Method terpisah untuk merakit JMenuBar agar konstruktor tetap rapi dan mudah dibaca
    private JMenuBar buatMenuBar() {
        // Membuat wadah utama menu bar di bagian atas jendela
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu File untuk menampung aksi sapa dan keluar
        JMenu menuFile = new JMenu("File");
        // Menambahkan mnemonic Alt+F sebagai shortcut keyboard untuk membuka menu File
        menuFile.setMnemonic(KeyEvent.VK_F);

        // Membuat item menu untuk menyapa semua hewan
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Memasang shortcut Ctrl+S agar item ini bisa dijalankan langsung dari keyboard
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        // Menambahkan aksi saat menu Sapa Semua Hewan dipilih
        itemSapaSemua.addActionListener(new ActionListener() {
            // Menjalankan dialog respons ketika pengguna memilih Sapa Semua Hewan
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menampilkan pesan standar sesuai contoh pada gambar ketentuan soal
                JOptionPane.showMessageDialog(GaleriHewan.this, "Semua hewan senang disapa olehmu!");
            }
        });

        // Membuat item menu untuk keluar dari aplikasi
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Memasang shortcut Ctrl+Q agar pengguna bisa keluar cepat lewat keyboard
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        // Menambahkan aksi klik yang mengarah ke method konfirmasi keluar bersama
        itemKeluar.addActionListener(new ActionListener() {
            // Memanggil konfirmasiKeluar agar perilakunya seragam dengan tombol X jendela
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menjalankan dialog konfirmasi sebelum aplikasi benar-benar ditutup
                konfirmasiKeluar();
            }
        });

        // Memasukkan item Sapa Semua Hewan ke urutan pertama menu File
        menuFile.add(itemSapaSemua);
        // Menambahkan garis pemisah agar aksi utama dan aksi keluar terpisah secara visual
        menuFile.addSeparator();
        // Memasukkan item Keluar di bawah garis pemisah
        menuFile.add(itemKeluar);

        // Membuat menu Bantuan untuk menampung petunjuk penggunaan aplikasi
        JMenu menuBantuan = new JMenu("Bantuan");
        // Menambahkan mnemonic Alt+B agar menu Bantuan bisa dibuka lewat keyboard
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Membuat item menu Cara Interaksi di dalam menu Bantuan
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Memasang shortcut F1 yang umum dipakai untuk membuka bantuan aplikasi
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Menambahkan aksi untuk menampilkan dialog petunjuk interaksi
        itemCaraInteraksi.addActionListener(new ActionListener() {
            // Method ini dijalankan ketika pengguna mengklik Cara Interaksi atau menekan F1
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menyiapkan tiga poin panduan interaksi sesuai gambar petunjuk pada soal
                String petunjuk = "\u2022 Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "\u2022 Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "\u2022 Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
                // Menampilkan dialog informasi dengan judul Petunjuk
                JOptionPane.showMessageDialog(
                        GaleriHewan.this,
                        petunjuk,
                        "Petunjuk",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Memasukkan item Cara Interaksi ke dalam menu Bantuan
        menuBantuan.add(itemCaraInteraksi);

        // Memasang menu File dan Bantuan ke dalam menu bar secara berurutan
        menuBar.add(menuFile);
        // Menambahkan menu Bantuan tepat di sebelah menu File
        menuBar.add(menuBantuan);

        // Mengembalikan menu bar yang sudah lengkap untuk dipasang ke frame
        return menuBar;
    }

    // Method reusable untuk membentuk satu kartu hewan agar tidak perlu menyalin kode tiga kali
    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suara, String sapaan, String faktaSingkat) {
        // Membuat panel kartu dengan BorderLayout supaya gambar berada di tengah dan label suara di bawah
        JPanel panelKartu = new JPanel(new BorderLayout(0, 10));
        // Mengatur latar awal kartu menjadi putih agar menyatu dengan panel galeri
        panelKartu.setBackground(Color.WHITE);
        // Memberi padding tipis di dalam kartu agar efek sorotan latar saat hover terlihat rapi
        panelKartu.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Membuat label penampung gambar dengan posisi rata tengah secara horizontal dan vertikal
        JLabel lblGambar = new JLabel("", SwingConstants.CENTER);
        // Menetapkan ukuran preferensi 190x190 piksel sesuai spesifikasi gambar kartu
        lblGambar.setPreferredSize(new Dimension(190, 190));
        // Mengubah kursor menjadi bentuk tangan saat berada di atas gambar agar terasa bisa diklik
        lblGambar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Menambahkan tooltip agar pengguna tahu gambar bisa diklik kiri atau klik kanan
        lblGambar.setToolTipText("Klik untuk menyapa " + namaHewan + " (klik kanan untuk opsi lain)");

        // Menyiapkan border kosong setebal 3 piksel sebagai keadaan normal agar layout tidak bergeser saat hover
        Border borderNormal = BorderFactory.createEmptyBorder(3, 3, 3, 3);
        // Menyiapkan border biru setebal 3 piksel untuk efek sorotan saat kursor masuk ke gambar
        Border borderHover = BorderFactory.createLineBorder(Color.BLUE, 3);
        // Memasang border normal terlebih dahulu pada label gambar
        lblGambar.setBorder(borderNormal);

        // Membungkus nama file ke objek File untuk memeriksa keberadaannya sebelum dimuat
        File fileGambar = new File(namaFile);
        // Mengecek apakah file gambar ada dan bukan berupa folder agar program tidak error
        if (fileGambar.exists() && fileGambar.isFile()) {
            // Membaca file gambar dari folder project ke dalam objek ImageIcon
            ImageIcon iconAsli = new ImageIcon(namaFile);
            // Mengubah skala gambar menjadi tepat 190x190 piksel tanpa memotong bagian gambar
            Image gambarSkala = iconAsli.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
            // Memasang gambar yang sudah diubah ukurannya ke label gambar
            lblGambar.setIcon(new ImageIcon(gambarSkala));
        } else {
            // Menampilkan teks pengganti jika file gambar belum tersedia di folder project
            lblGambar.setText("[" + namaFile + " tidak ditemukan]");
            // Mengaktifkan sifat opaque agar warna latar abu-abu pada label pengganti bisa terlihat
            lblGambar.setOpaque(true);
            // Memberi warna latar abu-abu sesuai ketentuan fallback saat gambar tidak ditemukan
            lblGambar.setBackground(Color.LIGHT_GRAY);
        }

        // Membuat label suara di bawah gambar dengan posisi teks di tengah
        JLabel lblSuara = new JLabel(suara, SwingConstants.CENTER);
        // Menggunakan huruf tebal untuk label suara sesuai ketentuan soal
        lblSuara.setFont(new Font("SansSerif", Font.BOLD, 13));
        // Mengatur warna awal teks suara menjadi hitam
        lblSuara.setForeground(Color.BLACK);

        // Membuat menu klik kanan (popup menu) pada gambar sebagai improvisasi interaksi
        JPopupMenu popupMenu = new JPopupMenu();
        // Membuat opsi klik kanan pertama untuk menyapa hewan ini
        JMenuItem popupSapa = new JMenuItem("Sapa " + namaHewan);
        // Menghubungkan opsi sapa pada popup ke dialog sapaan yang sama dengan klik kiri
        popupSapa.addActionListener(new ActionListener() {
            // Memunculkan dialog sapaan ketika pengguna memilih opsi dari menu klik kanan
            @Override
            public void actionPerformed(ActionEvent e) {
                // Memanggil helper dialog sapaan agar format pesannya tetap konsisten
                tampilkanSapaanHewan(namaHewan, sapaan);
            }
        });

        // Membuat opsi klik kanan kedua untuk melihat fakta singkat hewan
        JMenuItem popupInfo = new JMenuItem("Info " + namaHewan);
        // Menambahkan aksi untuk menampilkan dialog fakta singkat hewan terkait
        popupInfo.addActionListener(new ActionListener() {
            // Menjalankan dialog info saat opsi Info dipilih dari menu klik kanan
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menampilkan informasi singkat mengenai hewan yang diklik kanan
                JOptionPane.showMessageDialog(
                        GaleriHewan.this,
                        faktaSingkat,
                        "Info " + namaHewan,
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Memasukkan kedua item opsi ke dalam popup menu klik kanan
        popupMenu.add(popupSapa);
        // Menambahkan opsi info di bawah opsi sapa
        popupMenu.add(popupInfo);
        // Menempelkan popup menu ke label gambar agar otomatis muncul saat klik kanan
        lblGambar.setComponentPopupMenu(popupMenu);

        // Menyiapkan warna latar lembut untuk efek hover tambahan pada kartu
        Color warnaHoverKartu = new Color(240, 247, 255);

        // Memasang MouseAdapter pada gambar untuk menangani hover masuk, hover keluar, dan klik
        lblGambar.addMouseListener(new MouseAdapter() {
            // Dipanggil saat kursor mouse memasuki area gambar hewan
            @Override
            public void mouseEntered(MouseEvent e) {
                // Mengganti border gambar menjadi garis biru sebagai tanda sorotan
                lblGambar.setBorder(borderHover);
                // Mengubah warna teks suara menjadi biru agar serasi dengan border gambar
                lblSuara.setForeground(Color.BLUE);
                // Menambahkan tanda seru di akhir teks suara selama kursor berada di atas gambar
                lblSuara.setText(suara + "!");
                // Memberi sedikit warna biru pucat pada latar kartu sebagai efek hover tambahan
                panelKartu.setBackground(warnaHoverKartu);
            }

            // Dipanggil saat kursor mouse keluar meninggalkan area gambar hewan
            @Override
            public void mouseExited(MouseEvent e) {
                // Mengembalikan border gambar ke border kosong semula
                lblGambar.setBorder(borderNormal);
                // Mengembalikan warna teks suara menjadi hitam
                lblSuara.setForeground(Color.BLACK);
                // Menghapus tanda seru dengan mengembalikan teks suara asli
                lblSuara.setText(suara);
                // Mengembalikan warna latar kartu ke putih bersih
                panelKartu.setBackground(Color.WHITE);
            }

            // Dipanggil saat pengguna mengklik gambar hewan
            @Override
            public void mouseClicked(MouseEvent e) {
                // Memastikan hanya klik kiri yang memicu dialog sapaan agar tidak bentrok dengan popup klik kanan
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // Menampilkan dialog sapaan khusus milik hewan yang diklik
                    tampilkanSapaanHewan(namaHewan, sapaan);
                }
            }
        });

        // Membuat panel pembungkus dengan FlowLayout agar ukuran label gambar tetap terjaga 190x190 piksel
        JPanel pembungkusGambar = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        // Menjadikan pembungkus transparan supaya warna latar hover dari panelKartu ikut terlihat
        pembungkusGambar.setOpaque(false);
        // Memasukkan label gambar ke dalam pembungkus
        pembungkusGambar.add(lblGambar);

        // Menaruh pembungkus gambar di bagian tengah kartu
        panelKartu.add(pembungkusGambar, BorderLayout.CENTER);
        // Menaruh label suara di bagian bawah kartu
        panelKartu.add(lblSuara, BorderLayout.SOUTH);

        // Mengembalikan panel kartu yang sudah siap dipasang ke panel galeri
        return panelKartu;
    }

    // Helper kecil untuk menampilkan dialog sapaan satu hewan agar dipakai bersama oleh klik kiri dan popup menu
    private void tampilkanSapaanHewan(String namaHewan, String sapaan) {
        // Memformat pesan sesuai ketentuan "<nama hewan> berkata: "<sapaan>""
        String pesan = namaHewan + " berkata: \"" + sapaan + "\"";
        // Menampilkan dialog dengan judul "Sapa <nama hewan>"
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Sapa " + namaHewan,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Satu method terpusat untuk konfirmasi keluar yang dipanggil oleh tombol X dan menu File -> Keluar
    private void konfirmasiKeluar() {
        // Menampilkan dialog konfirmasi Ya/Tidak dengan judul dan pesan sesuai ketentuan soal
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        // Hanya menutup program apabila pengguna memilih tombol Yes/Ya
        if (pilihan == JOptionPane.YES_OPTION) {
            // Menghentikan seluruh proses aplikasi secara bersih
            System.exit(0);
        }
    }

    // Method improvisasi untuk menggambar ikon tapak hewan 32x32 secara programmatic tanpa perlu file tambahan
    private Image buatIconJendela() {
        // Menyiapkan kanvas gambar transparan berukuran 32x32 piksel
        BufferedImage icon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        // Mengambil objek Graphics2D untuk menggambar bentuk lingkaran halus
        Graphics2D g2 = icon.createGraphics();
        // Mengaktifkan anti-aliasing supaya tepi gambar ikon tidak bergerigi
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Mengatur warna biru lembut sebagai latar bulat ikon
        g2.setColor(new Color(45, 118, 232));
        // Menggambar lingkaran dasar ikon
        g2.fillOval(2, 2, 28, 28);

        // Mengganti warna kuas menjadi putih untuk menggambar bentuk tapak kaki hewan
        g2.setColor(Color.WHITE);
        // Menggambar bantalan tengah tapak kaki
        g2.fillOval(10, 15, 12, 10);
        // Menggambar jari kiri tapak kaki
        g2.fillOval(7, 10, 5, 6);
        // Menggambar jari tengah-kiri tapak kaki
        g2.fillOval(12, 7, 5, 6);
        // Menggambar jari tengah-kanan tapak kaki
        g2.fillOval(18, 7, 5, 6);
        // Menggambar jari kanan tapak kaki
        g2.fillOval(22, 11, 4, 5);

        // Membebaskan resource grafis setelah selesai menggambar
        g2.dispose();
        // Mengembalikan gambar ikon untuk dipasang ke frame
        return icon;
    }

    // Titik awal eksekusi program Java
    public static void main(String[] args) {
        // Membungkus pengaturan Look and Feel dengan try-catch karena bisa melempar exception
        try {
            // Mengaktifkan tampilan bawaan sistem operasi agar tombol dan dialog menyerupai aplikasi native
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Mencetak jejak error jika Look and Feel gagal dimuat, namun program tetap berjalan normal
            e.printStackTrace();
        }

        // Menjalankan pembuatan GUI di Event Dispatch Thread (EDT) agar komponen Swing aman dan responsif
        SwingUtilities.invokeLater(new Runnable() {
            // Method run dijalankan di thread khusus UI Swing
            @Override
            public void run() {
                // Membuat objek jendela GaleriHewan
                GaleriHewan aplikasi = new GaleriHewan();
                // Menampilkan jendela aplikasi ke layar pengguna
                aplikasi.setVisible(true);
            }
        });
    }
}