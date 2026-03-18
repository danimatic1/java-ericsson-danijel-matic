package zadatak4;

import java.io.*;
import java.util.Scanner;

public class BinDat {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite putanju do originalne datoteke:");
        String putanja1 = sc.nextLine();

        System.out.println("Unesite putanju za kopiju:");
        String putanja2 = sc.nextLine();

        File f1 = new File(putanja1);
        File f2 = new File(putanja2);

        if (!f1.exists()) {
            System.out.println("Datoteka ne postoji.");
            return;
        }

        if (f2.exists()) {
            System.out.println("Vec postoji. Zelite li ju prepisati? (Y/N)");
            String odg = sc.nextLine();

            if (odg.equals("N") || odg.equals("n")) {
                System.out.println("Upisite novi naziv:");
                putanja2 = sc.nextLine();
                f2 = new File(putanja2);
            }
        }

        try {
            FileInputStream ulaz = new FileInputStream(f1);
            FileOutputStream izlaz = new FileOutputStream(f2);

            int x;

            while ((x = ulaz.read()) != -1) {
                izlaz.write(x);
            }

            ulaz.close();
            izlaz.close();

            System.out.println("Kopiranje gotovo.");

        } catch (Exception e) {
            System.out.println("Greska.");
        }

        if (f2.exists()) {
            System.out.println("Datoteka je kopirana.");
        }

        System.out.println("Zelite li obrisati kopiju? (Y/N)");
        String brisi = sc.nextLine();

        if (brisi.equals("D") || brisi.equals("d")) {
            if (f2.exists()) {
                boolean obrisano = f2.delete();

                if (obrisano) {
                    System.out.println("Obrisano.");
                } else {
                    System.out.println("Nije obrisano.");
                }
            }
        }

        sc.close();
    }
}
