import java.util.Scanner;

public class Studenti {

    static Scanner sc = new Scanner(System.in);

    public static void evidenceVeku() {
        System.out.print("Zadej věk studenta: ");
        int vek = sc.nextInt();

        System.out.println("Věk studenta je: " + vek);
    }

    public static void kontrolaPristupu() {
        System.out.print("Zadej věk studenta: ");
        int vek = sc.nextInt();

        if (vek >= 18) {
            System.out.println("Přístup povolen.");
        } else {
            System.out.println("Přístup zamítnut.");
        }
    }

    public static void hodnoceniStudenta() {
        System.out.print("Zadej známku studenta 1–5: ");
        int znamka = sc.nextInt();

        switch (znamka) {
            case 1:
                System.out.println("Výborný");
                break;
            case 2:
                System.out.println("Chvalitebný");
                break;
            case 3:
                System.out.println("Dobrý");
                break;
            case 4:
                System.out.println("Dostatečný");
                break;
            case 5:
                System.out.println("Nedostatečný");
                break;
            default:
                System.out.println("Neplatná známka");
        }
    }

    public static void porovnaniStudentu() {
        System.out.print("Zadej známku studenta A: ");
        int znamkaA = sc.nextInt();

        System.out.print("Zadej známku studenta B: ");
        int znamkaB = sc.nextInt();

        if (znamkaA == znamkaB) {
            System.out.println("Stejný výsledek");
        } else if (znamkaA < znamkaB) {
            System.out.println("Student A má lepší známku");
        } else {
            System.out.println("Student B má lepší známku");
        }
    }

    public static void stipendium() {
        System.out.print("Zadej věk studenta: ");
        int vek = sc.nextInt();

        System.out.print("Zadej známku studenta: ");
        int znamka = sc.nextInt();

        if (vek < 26 && (znamka == 1 || znamka == 2)) {
            System.out.println("Student má nárok na stipendium.");
        } else {
            System.out.println("Student nemá nárok na stipendium.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Úkol 1: Evidence věku ===");
        evidenceVeku();

        System.out.println("\n=== Úkol 2: Kontrola přístupu ===");
        kontrolaPristupu();

        System.out.println("\n=== Úkol 3: Hodnocení studenta ===");
        hodnoceniStudenta();

        System.out.println("\n=== Úkol 4: Porovnání studentů ===");
        porovnaniStudentu();

        System.out.println("\n=== Úkol 5: Rozhodnutí o stipendiu ===");
        stipendium();

        sc.close();
    }
}
