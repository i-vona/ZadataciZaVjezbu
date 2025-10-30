import java.util.Arrays;
import java.util.Scanner;

public class Zadatak2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite koju kolicinu visina zelite unijeti:");
        int kolicina = sc.nextInt();
        double[] visine = new double[kolicina];
        double zbrojVisina = 0;

        for (int i = 0; i < visine.length; i++) {
            System.out.println("Unesite visinu broj " + (i + 1) + ": ");
            visine[i] = sc.nextDouble();
            zbrojVisina += visine[i];
        }

//         Izračun Prosjeka:
        double prosjekVisina = zbrojVisina / (double) kolicina;
        double prosjecnaVisina = Math.round(prosjekVisina * 100.0) / 100/0;
        System.out.println("Prosjecna visina: " + prosjecnaVisina + " metara");


//        Pronalaženje Ekstrema:
        double najnizaVisina = 0;
        double najvisaVisina = 0;

        for (int i = 0; i < visine.length; i++) {
            if (visine[i] > najvisaVisina) {
                najvisaVisina = visine[i];
            }

            najnizaVisina = visine[i];
            if (visine[i] < najnizaVisina) {
                najnizaVisina = visine[i];
            }
        }

        System.out.println("Najniza visina: " + najnizaVisina + " metara");
        System.out.println("Najvisa visina: " + najvisaVisina + " metara");

//        Prebrojavanje:
        int iznadProsjeka = 0;
        int visinaIspod175 = 0;

        for (int i = 0; i < visine.length; i++) {
            if (visine[i] > prosjekVisina) {
                iznadProsjeka++;
            }

            if (visine[i] < 1.75) {
                visinaIspod175++;
            }
        }

        System.out.println("Broj studenata iznad prosjeka (" + prosjekVisina + "m): " + iznadProsjeka);
        System.out.println("Broj studenata ispod 1.75m: " + visinaIspod175);
    }
}
