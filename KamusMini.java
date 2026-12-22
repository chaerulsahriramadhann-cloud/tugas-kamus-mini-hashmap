import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class KamusMini extends JFrame {
    private final HashMap<String, String> kamus = new HashMap<>();
    private final JTextField inputKata = new JTextField(18);
    private final JTextField outputArti = new JTextField(18);

    public KamusMini() {
        setTitle("Kamus Mini Inggris - Indonesia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(440, 250);
        setLocationRelativeTo(null);
        isiKamus();

        JLabel judul = new JLabel("KAMUS MINI", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        outputArti.setEditable(false);

        JButton terjemahkan = new JButton("Terjemahkan");
        JButton bersihkan = new JButton("Bersihkan");

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 12));
        form.add(new JLabel("Kata (Inggris):"));
        form.add(inputKata);
        form.add(new JLabel("Terjemahan:"));
        form.add(outputArti);

        JPanel tombol = new JPanel();
        tombol.add(terjemahkan);
        tombol.add(bersihkan);

        setLayout(new BorderLayout(12, 12));
        add(judul, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(tombol, BorderLayout.SOUTH);

        terjemahkan.addActionListener(e -> cariKata());
        inputKata.addActionListener(e -> cariKata());
        bersihkan.addActionListener(e -> {
            inputKata.setText("");
            outputArti.setText("");
            inputKata.requestFocus();
        });
    }

    private void isiKamus() {
        kamus.put("apple", "apel");
        kamus.put("book", "buku");
        kamus.put("house", "rumah");
        kamus.put("school", "sekolah");
        kamus.put("teacher", "guru");
        kamus.put("student", "siswa");
        kamus.put("water", "air");
        kamus.put("food", "makanan");
        kamus.put("rice", "nasi");
        kamus.put("bread", "roti");
        kamus.put("milk", "susu");
        kamus.put("coffee", "kopi");
        kamus.put("tea", "teh");
        kamus.put("table", "meja");
        kamus.put("chair", "kursi");
        kamus.put("door", "pintu");
        kamus.put("window", "jendela");
        kamus.put("computer", "komputer");
        kamus.put("keyboard", "papan ketik");
        kamus.put("mouse", "tetikus");
        kamus.put("phone", "telepon");
        kamus.put("bag", "tas");
        kamus.put("pen", "pulpen");
        kamus.put("pencil", "pensil");
        kamus.put("paper", "kertas");
        kamus.put("notebook", "buku catatan");
        kamus.put("eraser", "penghapus");
        kamus.put("ruler", "penggaris");
        kamus.put("clock", "jam");
        kamus.put("time", "waktu");
        kamus.put("day", "hari");
        kamus.put("night", "malam");
        kamus.put("morning", "pagi");
        kamus.put("afternoon", "siang");
        kamus.put("evening", "sore");
        kamus.put("today", "hari ini");
        kamus.put("tomorrow", "besok");
        kamus.put("yesterday", "kemarin");
        kamus.put("family", "keluarga");
        kamus.put("father", "ayah");
        kamus.put("mother", "ibu");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("sister", "saudara perempuan");
        kamus.put("friend", "teman");
        kamus.put("people", "orang-orang");
        kamus.put("child", "anak");
        kamus.put("man", "pria");
        kamus.put("woman", "wanita");
        kamus.put("city", "kota");
        kamus.put("village", "desa");
        kamus.put("road", "jalan");
        kamus.put("car", "mobil");
        kamus.put("motorcycle", "sepeda motor");
        kamus.put("bicycle", "sepeda");
        kamus.put("bus", "bus");
        kamus.put("train", "kereta");
        kamus.put("airplane", "pesawat");
        kamus.put("sun", "matahari");
        kamus.put("moon", "bulan");
        kamus.put("star", "bintang");
        kamus.put("sky", "langit");
        kamus.put("cloud", "awan");
        kamus.put("rain", "hujan");
        kamus.put("wind", "angin");
        kamus.put("fire", "api");
        kamus.put("earth", "bumi");
        kamus.put("tree", "pohon");
        kamus.put("flower", "bunga");
        kamus.put("leaf", "daun");
        kamus.put("animal", "hewan");
        kamus.put("cat", "kucing");
        kamus.put("dog", "anjing");
        kamus.put("bird", "burung");
        kamus.put("fish", "ikan");
        kamus.put("chicken", "ayam");
        kamus.put("cow", "sapi");
        kamus.put("horse", "kuda");
        kamus.put("waterfall", "air terjun");
        kamus.put("river", "sungai");
        kamus.put("mountain", "gunung");
        kamus.put("sea", "laut");
        kamus.put("beach", "pantai");
        kamus.put("beautiful", "indah");
        kamus.put("good", "baik");
        kamus.put("bad", "buruk");
        kamus.put("big", "besar");
        kamus.put("small", "kecil");
        kamus.put("long", "panjang");
        kamus.put("short", "pendek");
        kamus.put("fast", "cepat");
        kamus.put("slow", "lambat");
        kamus.put("hot", "panas");
        kamus.put("cold", "dingin");
        kamus.put("happy", "senang");
        kamus.put("sad", "sedih");
        kamus.put("read", "membaca");
        kamus.put("write", "menulis");
        kamus.put("eat", "makan");
        kamus.put("drink", "minum");
        kamus.put("sleep", "tidur");
        kamus.put("walk", "berjalan");
        kamus.put("run", "berlari");
        kamus.put("study", "belajar");
        kamus.put("work", "bekerja");
        kamus.put("play", "bermain");
    }

    private void cariKata() {
        String key = inputKata.getText().trim().toLowerCase();
        if (key.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu.");
            return;
        }

        String arti = kamus.get(key);
        if (arti == null) {
            outputArti.setText("");
            JOptionPane.showMessageDialog(this, "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            outputArti.setText(arti);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}
