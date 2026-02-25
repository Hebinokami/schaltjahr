import java.util.Scanner;

public class Projekt_Schaltjahr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Schaltjahrberechnung");
        System.out.println("====================");

        while (true) {
            System.out.print("Bitte eine Jahreszahl eingeben (0 zum Beenden): ");
            int jahr = sc.nextInt();

            if (jahr == 0) {
                System.out.println("Programm beendet.");
                break;
            }

            if (jahr % 400 == 0) {
                System.out.println(jahr + " ist ein Schaltjahr");
            } else if (jahr % 100 == 0) {
                System.out.println(jahr + " ist kein Schaltjahr weil: Es handelt sich um ein Jahrhundert");
            } else if (jahr % 4 == 0) {
                System.out.println(jahr + " ist ein Schaltjahr");
            } else {
                System.out.println(jahr + " ist kein Schaltjahr weil: Ihre Eingabe ist nicht durch 4 teilbar");
            }

            System.out.println(); // Leerzeile für bessere Lesbarkeit
        }

        sc.close();
    }
}