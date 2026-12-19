import javax.swing.*;
import java.awt.*;

public class FIFOSimulasyonu {
    // Bellekte üç sayfalık yer vardır. -1 boş çerçeveyi gösterir.
    static String hesapla(String dizi) {
        int[] bellek = {-1, -1, -1};
        int sira = 0, hata = 0, isabet = 0;
        String[] sayfalar = dizi.trim().split("\\s+");
        if (sayfalar.length > 30) throw new IllegalArgumentException();

        String sonuc = String.format("%-8s %-7s %-7s %-7s %s%n",
                "Sayfa", "Yer 1", "Yer 2", "Yer 3", "Durum");

        for (String deger : sayfalar) {
            int sayfa = Integer.parseInt(deger);
            if (sayfa < 0 || sayfa > 99) throw new IllegalArgumentException();

            boolean bulundu = false;
            for (int i = 0; i < bellek.length; i++) {
                if (bellek[i] == sayfa) bulundu = true;
            }

            String durum;
            if (bulundu) {
                isabet++;
                durum = "İsabet";
            } else {
                hata++;
                bellek[sira] = sayfa;
                sira = (sira + 1) % bellek.length;
                durum = "Sayfa hatası";
            }

            sonuc += String.format("%-8d %-7s %-7s %-7s %s%n", sayfa,
                    bellek[0] == -1 ? "-" : bellek[0],
                    bellek[1] == -1 ? "-" : bellek[1],
                    bellek[2] == -1 ? "-" : bellek[2], durum);
        }

        return sonuc + "\nToplam sayfa hatası: " + hata +
                "\nToplam isabet: " + isabet;
    }

    static JPanel arayuz() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("FIFO Sayfa Değiştirme Simülasyonu"));

        JTextField dizi = new JTextField("1 2 3 1 4 2 5");
        JButton buton = new JButton("Hesapla");
        JPanel giris = new JPanel(new GridLayout(3, 1, 5, 5));
        giris.add(new JLabel("Sayfa numaraları (boşlukla ayırınız):"));
        giris.add(dizi);
        giris.add(buton);

        JTextArea sonuc = new JTextArea(13, 47);
        sonuc.setFont(new Font("Monospaced", Font.PLAIN, 16));
        sonuc.setEditable(false);

        buton.addActionListener(e -> {
            try {
                sonuc.setText(hesapla(dizi.getText()));
            } catch (IllegalArgumentException ex) {
                sonuc.setText("1-30 adet, 0 ile 99 arasında tam sayı giriniz.");
            }
        });

        panel.add(giris, BorderLayout.NORTH);
        panel.add(new JScrollPane(sonuc), BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        JFrame pencere = new JFrame("FIFO Sayfa Değiştirme Simülasyonu");
        pencere.setContentPane(arayuz());
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pencere.pack();
        pencere.setLocationRelativeTo(null);
        pencere.setVisible(true);
    }
}
