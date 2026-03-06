import java.util.Scanner;

public class CaesarCipher {

    public static String verschluesseln(String text, int verschiebung) {
        StringBuilder ergebnis = new StringBuilder();
        int shift = ((verschiebung % 26) + 26) % 26;

        for (char zeichen : text.toCharArray()) {
            if (zeichen >= 'a' && zeichen <= 'z') {
                char neu = (char) ('a' + (zeichen - 'a' + shift) % 26);
                ergebnis.append(neu);
            } else if (zeichen >= 'A' && zeichen <= 'Z') {
                char neu = (char) ('A' + (zeichen - 'A' + shift) % 26);
                ergebnis.append(neu);
            } else {
                ergebnis.append(zeichen);
            }
        }

        return ergebnis.toString();
    }

    public static String entschluesseln(String text, int verschiebung) {
        return verschluesseln(text, -verschiebung);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Text eingeben: ");
        String text = scanner.nextLine();

        System.out.print("Verschiebung eingeben (z. B. 3): ");
        int verschiebung = scanner.nextInt();

        String geheim = verschluesseln(text, verschiebung);
        String klartext = entschluesseln(geheim, verschiebung);

        System.out.println("Verschlüsselt: " + geheim);
        System.out.println("Entschlüsselt: " + klartext);

        scanner.close();
    }
}
