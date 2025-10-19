import java.util.Scanner;

public class CaesarCipher {

    public static void main(String[] args) {
        Scanner giris = new Scanner(System.in);

        System.out.println("=== Caesar Şifreleme Programı ===");
        System.out.println("1 - Bir mesajı şifrele");
        System.out.println("2 - Bir şifreli mesajı çöz (anahtar ile)");
        System.out.println("3 - Bir şifreli mesajı çöz (brute-force)");
        System.out.print("Bir seçenek seçiniz: ");
        int secim = giris.nextInt();
        giris.nextLine();
            if (secim == 1) {
            System.out.print("Şifrelemek istediğiniz mesajı giriniz: ");
            String sifrelenecekMetin = giris.nextLine();

            System.out.print("Kaç harf kaydırılacağını (pozitif veya negatif değer olabilir) giriniz: ");
            int kaydirmaAnahtari = giris.nextInt();

            String sifreliMetin = sifrelemeIslemi(sifrelenecekMetin, kaydirmaAnahtari);
            System.out.println("Şifrelenmiş Mesaj: " + sifreliMetin);

        } else if (secim == 2) {
            System.out.print("Şifreli mesajı giriniz: ");
            String sifreliMesaj = giris.nextLine();

            System.out.print("Şifreleme için kullanılan anahtarı giriniz: ");
            int cozmeAnahtari = giris.nextInt();

            String cozulmusMesaj = sifrelemeIslemi(sifreliMesaj, -cozmeAnahtari);
            System.out.println("Çözülmüş Mesaj: " + cozulmusMesaj);

        } else if (secim == 3) {
            System.out.print("Şifreli mesajı giriniz: ");
            String bruteForceMesaji = giris.nextLine();

            System.out.println("Brute-force ile şifre çözme denemeleri:");
            for (int anahtar = 1; anahtar < 26; anahtar++) {
                String deneme = sifrelemeIslemi(bruteForceMesaji, -anahtar);
                System.out.println("Anahtar: " + anahtar + " -> " + deneme);
            }

        } else {
            System.out.println("Geçersiz seçenek. Program sonlanıyor.");
        }

        giris.close();
    }

    private static String sifrelemeIslemi(String metin, int anahtar) {
        StringBuilder sonuc = new StringBuilder();

        for (char karakter : metin.toCharArray()) {
            if (Character.isLetter(karakter)) {
                char temel = Character.isUpperCase(karakter) ? 'A' : 'a';
                char kaydirilmis = (char) ((karakter - temel + anahtar + 26) % 26 + temel);
                sonuc.append(kaydirilmis);
            } else {
                sonuc.append(karakter);
            }
        }

        return sonuc.toString();
    }
}
