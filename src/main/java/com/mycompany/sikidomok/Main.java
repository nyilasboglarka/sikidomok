package com.mycompany.sikidomok;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

/**
 * The main class containing the entry point of the program.
 * The main method only calls the run method, which requests the user input,
 * reads the specified file, fills the array containing the geometric shapes,
 * and determines how many of the read shapes contain the specified point.
 */
public class Main {

    /**
     * The entry point of the program. It runs the program on the standard
     * input and output.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        run(System.in, System.out);
    }

    /**
     * Runs the whole program: requests the point and the file name, reads the
     * shapes from the file and prints the number of shapes containing the point,
     * or an error message if something goes wrong.
     *
     * @param be The stream the user input is read from.
     * @param ki The stream the results and the error messages are written to.
     */
    public static void run(InputStream be, PrintStream ki) {
        Scanner olvaso = new Scanner(be);
        olvaso.useLocale(Locale.US);

        try {
            ki.print("Kerem a pont X koordinatajat: ");
            double pontX = olvaso.nextDouble();

            ki.print("es Y koordinatajat: ");
            double pontY = olvaso.nextDouble();

            Pont vizsgaltPont = new Pont(pontX, pontY);

            ki.print("Kerem a fajl nevet: ");
            String fajlNev = olvaso.next();

            try (Scanner fajlOlvaso = new Scanner(new File(fajlNev))) {
                fajlOlvaso.useLocale(Locale.US);

                int db = fajlOlvaso.nextInt();
                if (db <= 0) {
                    ki.println("A sikidomok szamanak > 0");
                    return;
                }

                Sikidom[] idomok = new Sikidom[db];

                for (int i = 0; i < db; i++) {
                    String tipus = fajlOlvaso.next();
                    double x = fajlOlvaso.nextDouble();
                    double y = fajlOlvaso.nextDouble();
                    double meret = fajlOlvaso.nextDouble();

                    Pont k = new Pont(x, y);

                    switch (tipus) {
                        case "c":
                            idomok[i] = new Kor(k, meret);
                            break;
                        case "s":
                            idomok[i] = new Negyzet(k, meret);
                            break;
                        case "t":
                            idomok[i] = new SzabalyosHaromszog(k, meret);
                            break;
                        case "h":
                            idomok[i] = new SzabalyosHatszog(k, meret);
                            break;
                        default:
                            ki.println("Ismeretlen tipus");
                            return;
                    }
                }

                int talalat = 0;
                for (Sikidom idom : idomok) {
                    if (idom.tartalmazza(vizsgaltPont)) {
                        talalat++;
                    }
                }

                ki.println("Osszesen " + talalat + " db sikidom tartalmazza a pontot");

            } catch (FileNotFoundException e) {
                ki.println("A megadott fajl nem talalhato");
            } catch (Exception e) {
                ki.println("A fajl tartalma hibas");
            }

        } catch (Exception e) {
            ki.println("Hiba tortent beolvasaskor");
        }
    }
}