import java.util.Scanner;

public class Main {
    public static void main() {

        double[] novcanice = {500, 200, 100, 50, 20, 10, 5, 2, 1, 0.50, 0.20, 0.10, 0.05, 0.02, 0.01};

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite iznos:");
        double iznos = Double.parseDouble(sc.nextLine());

        System.out.println("Morate uzvratiti:");

        for (int i = 0; i < novcanice.length; i++) {
            double vrijednost = novcanice[i];
            int brojNovcanica = (int) (iznos / vrijednost);

            if (brojNovcanica > 0) {
                System.out.println(brojNovcanica + " * " + vrijednost);
                iznos = iznos - brojNovcanica * vrijednost;
                iznos = Math.round(iznos * 100.0) / 100.0;
            }
        }
    }
}
