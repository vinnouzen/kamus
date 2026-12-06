import java.awt.*;
import java.util.HashMap;
import java.util.Locale;
import java.util.NoSuchElementException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class KamusMini extends JPanel {
    private final HashMap<String, String> kamus = new HashMap<>();
    final JTextField input = new JTextField(18);
    final JButton cari = new JButton("Cari");
    final JLabel hasil = new JLabel("Masukkan kata untuk melihat artinya.");

    private final JPanel panelHasil = new JPanel(new GridLayout(2, 1, 0, 4));
    private final JLabel status = new JLabel("Hasil terjemahan");
    private final Color biruMuda = new Color(228, 242, 255);

    public KamusMini() {
        String data = """
            apple=apel
            banana=pisang
            orange=jeruk
            mango=mangga
            grape=anggur
            pineapple=nanas
            strawberry=stroberi
            coconut=kelapa
            watermelon=semangka
            papaya=pepaya
            cat=kucing
            dog=anjing
            bird=burung
            fish=ikan
            horse=kuda
            cow=sapi
            goat=kambing
            chicken=ayam
            duck=bebek
            rabbit=kelinci
            book=buku
            pencil=pensil
            pen=pulpen
            ruler=penggaris
            eraser=penghapus
            paper=kertas
            bag=tas
            chair=kursi
            table=meja
            door=pintu
            window=jendela
            roof=atap
            floor=lantai
            wall=dinding
            kitchen=dapur
            bedroom=kamar tidur
            bathroom=kamar mandi
            garden=kebun
            house=rumah
            fence=pagar
            red=merah
            blue=biru
            green=hijau
            yellow=kuning
            black=hitam
            white=putih
            purple=ungu
            gray=abu-abu
            brown=cokelat
            pink=merah muda
            head=kepala
            hair=rambut
            eye=mata
            ear=telinga
            nose=hidung
            mouth=mulut
            tooth=gigi
            hand=tangan
            finger=jari
            knee=lutut
            sun=matahari
            moon=bulan
            star=bintang
            sky=langit
            cloud=awan
            rain=hujan
            wind=angin
            river=sungai
            sea=laut
            mountain=gunung
            read=membaca
            write=menulis
            eat=makan
            drink=minum
            sleep=tidur
            walk=berjalan
            run=berlari
            swim=berenang
            jump=melompat
            sing=bernyanyi
            teacher=guru
            student=pelajar
            doctor=dokter
            nurse=perawat
            farmer=petani
            driver=pengemudi
            pilot=pilot
            engineer=insinyur
            baker=pembuat roti
            painter=pelukis
            computer=komputer
            keyboard=papan ketik
            screen=layar
            file=berkas
            folder=folder
            network=jaringan
            password=kata sandi
            memory=memori
            data=data
            software=perangkat lunak
            """;
        for (String baris : data.split("\n")) {
            String[] pasangan = baris.split("=", 2);
            kamus.put(pasangan[0], pasangan[1]);
        }

        setLayout(new BorderLayout(0, 18));
        setBackground(new Color(248, 249, 251));
        setBorder(new EmptyBorder(24, 26, 24, 26));
        JPanel atas = new JPanel(new GridLayout(0, 1, 0, 4));
        atas.setOpaque(false);
        JLabel judul = new JLabel("Kamus Mini");
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 28f));
        atas.add(judul);
        atas.add(new JLabel("Inggris ke Indonesia"));
        add(atas, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new BorderLayout(8, 6));
        JLabel label = new JLabel("Kata bahasa Inggris");
        label.setLabelFor(input);
        tengah.setOpaque(false);
        input.setPreferredSize(new Dimension(280, 36));
        input.setMargin(new Insets(4, 8, 4, 8));
        cari.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        cari.setBackground(new Color(18, 106, 212));
        cari.setForeground(Color.WHITE);
        cari.setBorder(new EmptyBorder(6, 20, 6, 20));
        cari.setOpaque(true);
        tengah.add(label, BorderLayout.NORTH);
        tengah.add(input, BorderLayout.CENTER);
        tengah.add(cari, BorderLayout.EAST);
        add(tengah, BorderLayout.CENTER);
        panelHasil.setBorder(new EmptyBorder(12, 16, 12, 16));
        panelHasil.setBackground(biruMuda);
        hasil.setFont(hasil.getFont().deriveFont(Font.BOLD, 17f));
        panelHasil.add(status);
        panelHasil.add(hasil);
        add(panelHasil, BorderLayout.SOUTH);
        cari.addActionListener(e -> cariKata());
        input.addActionListener(e -> cariKata());
    }

    private void cariKata() {
        String kata = input.getText().strip().toLowerCase(Locale.ROOT);
        try {
            String arti = kamus.get(kata);
            if (arti == null) {
                throw new NoSuchElementException("Kata tidak ada di kamus");
            }
            panelHasil.setBackground(biruMuda);
            status.setText("Hasil terjemahan");
            hasil.setForeground(new Color(30, 46, 65));
            hasil.setText(arti);
        } catch (NoSuchElementException e) {
            panelHasil.setBackground(new Color(255, 234, 218));
            status.setText("Terjemahan tidak ditemukan");
            hasil.setForeground(new Color(156, 50, 36));
            hasil.setText(e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Kamus Mini");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new KamusMini());
            frame.pack();
            frame.setMinimumSize(frame.getSize());
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
