import com.sun.security.jgss.GSSUtil;

import javax.swing.plaf.synth.SynthSpinnerUI;
import java.util.Scanner;

public class Practice {
    static void main() {
        System.out.print("Hello Word ");
        System.out.println("I am a Programmer");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Kérek egy számot:");
        int szam=scanner.nextInt();
        System.out.println("Kérek még egy számot:");
        int number=scanner.nextInt();
        System.out.println("Két szám összege: "+(szam+number));
        System.out.println("Két szám különbsége: "+(szam-number));
        System.out.println("Két szám szorzata: "+(szam*number));
        System.out.println("Két szám hányadosa: "+(szam/(double)number));

    }
}
