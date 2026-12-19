import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class FCFSSimulasyonu {
    // Tüm süreçlerin varış zamanı 0 kabul edilir.
    static String hesapla(int[] sureler) {
        int zaman = 0, toplamBekleme = 0, toplamDonus = 0;
        String sonuc = String.format("%-8s %8s %8s %8s%n",
                "Süreç", "Çalışma", "Bekleme", "Dönüş");
        String gantt = "0";

        for (int i = 0; i < sureler.length; i++) {
            if (sureler[i] < 1 || sureler[i] > 10000)
                throw new IllegalArgumentException();

            int bekleme = zaman;
            zaman = zaman + sureler[i];
            int donus = zaman;

            toplamBekleme += bekleme;
            toplamDonus += donus;
            sonuc += String.format("P%-7d %8d %8d %8d%n",
                    i + 1, sureler[i], bekleme, donus);
            gantt += " -- P" + (i + 1) + " -- " + zaman;
        }

        return sonuc + "\nGantt şeması (ms)\n" + gantt +
                String.format(Locale.forLanguageTag("tr-TR"),
                        "%n%nOrtalama bekleme: %.2f ms%nOrtalama dönüş: %.2f ms",
                        (double) toplamBekleme / sureler.length,
                        (double) toplamDonus / sureler.length);
    }

    static JPanel arayuz() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("FCFS İşlemci Zamanlama Simülasyonu"));

        JTextField p1 = new JTextField("8"), p2 = new JTextField("4");
        JTextField p3 = new JTextField("2");
        JPanel giris = new JPanel(new GridLayout(4, 2, 6, 6));
        giris.add(new JLabel("P1 çalışma süresi (ms):")); giris.add(p1);
        giris.add(new JLabel("P2 çalışma süresi (ms):")); giris.add(p2);
        giris.add(new JLabel("P3 çalışma süresi (ms):")); giris.add(p3);
        giris.add(new JLabel("Tüm varış zamanları: 0 ms"));
        JButton buton = new JButton("Hesapla");
        giris.add(buton);

        JTextArea sonuc = new JTextArea(11, 40);
        sonuc.setFont(new Font("Monospaced", Font.PLAIN, 16));
        sonuc.setEditable(false);
        buton.addActionListener(e -> {
            try {
                int[] sureler = {Integer.parseInt(p1.getText().trim()),
                        Integer.parseInt(p2.getText().trim()), Integer.parseInt(p3.getText().trim())};
                sonuc.setText(hesapla(sureler));
            } catch (IllegalArgumentException ex) {
                sonuc.setText("Lütfen 1-10000 arasında tam sayı giriniz.");
            }
        });
        panel.add(giris, BorderLayout.NORTH);
        panel.add(new JScrollPane(sonuc), BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        JFrame pencere = new JFrame("FCFS İşlemci Zamanlama Simülasyonu");
        pencere.setContentPane(arayuz());
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pencere.pack();
        pencere.setLocationRelativeTo(null);
        pencere.setVisible(true);
    }
}
