import java.util.Scanner;

public class Practice {
    static void main() {
        //Számológép konzol app magyar nyelven
        System.out.print("Szia Világ! ");
        System.out.println("Én egy számológép alkalmazás vagyok.");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Kérek egy számot: ");
        int szam1 =scanner.nextInt();
        System.out.println("Kérek még egy számot:");
        int szam2 =scanner.nextInt();
        System.out.println("Két szám összege: "+(szam1 + szam2));
        System.out.println("Két szám különbsége: "+(szam1 - szam2));
        System.out.println("Két szám szorzata: "+(szam1 * szam2));
        System.out.println("Két szám hányadosa: "+(szam1 /(double) szam2));

    }
}
