import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int earnings = 0;
        int spendings = 0;

        while (true) {
            Menu();
            String op = scanner.nextLine();
            if (op.equals("end")){
                break;
            }

            switch (op) {
                case "1" :
                    System.out.println("Введите сумму дохода:");
                    earnings += Integer.parseInt(scanner.nextLine()) ;
                    break;
                case "2" :
                    System.out.println("Введите сумму расхода:");
                    spendings += Integer.parseInt(scanner.nextLine()) ;
                    break;
                case "3" :
                    chooseTax(earnings, spendings);


                    break;
                default :
                    System.out.println("Ошибка ввода");

            }
        }

    }

    private static void chooseTax(int earnings, int spendings) {
        int tax6 = SimpleTax(earnings);
        int tax15 =DiffiultTax(earnings, spendings);

        if (tax6 == tax15){
            System.out.println("Можете выбрать любую систему налогообложения");
            System.out.println("Ваш налог составит: " + tax6 + " рублей");
        } else {
            int minTax = Math.min(tax15, tax6);
            int maxTax = Math.max(tax15, tax6);
            String taxSystem = tax6 < tax15 ? "УСН доходы" : "УСН доходы минус расходы";

            System.out.println("Мы советуем вам " + taxSystem);
            System.out.println("Ваш налог составит: " + minTax + " рублей");
            System.out.println("Налог на другой системе составит: " + maxTax + " рублей");
            System.out.println("Экономия: " + (maxTax - minTax) +" рублей");
        }

    }

    private static int DiffiultTax(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax > 0) {
            return tax;
        } else {
            return 0;
        }
    }

    private static int SimpleTax(int earnings) {
        return earnings * 6 / 100;
    }

    private static void Menu() {
        System.out.println("Выберите операцию и введите её номер:\n" +
                "1. Добавить новый доход\n" +
                "2. Добавить новый расход\n" +
                "3. Выбрать систему налогообложения\n" );

    }
}