import java.util.Scanner;
public class Practic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int revenues = 0;
        int expenses = 0;

        while (true) {
            System.out.println("Выберите операцию и введите номер");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3.Выбрать систему налогооблажениия");

            String input = scanner.nextLine();
            if("end".equals(input)) {

                break;
            }

            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String moneyStr = scanner.nextLine();
                    int money = Integer.parseInt(moneyStr);
                    revenues += money;
                break;
                case 2:
                System.out.println("Введите сумму расхода:");
                String spendStr = scanner.nextLine();
                int spend = Integer.parseInt(spendStr);
                expenses +=spend;
                break;
                case 3:
                    int tax6 = taxRevenues(revenues);
                    int tax15 = taxRevenuesMinusExpenses(revenues,expenses);

                    if (tax6 < tax15) {
                        System.out.println("Мы советуем вам УСН доходы");
                        System.out.println("Ваш налог составит:" + tax6 + "рублей");
                        System.out.println("Налог на другой системе:" + tax15 + "реблей");
                        System.out.println("Экономия:" + (tax15 - tax6) + "рублей");
                    } else if (tax15 < tax6) {
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                        System.out.println("Ваш налог составит: " + tax15 + " рублей");
                        System.out.println("Налог на другой системе: " + tax6 + " рублей");
                        System.out.println("Экономия: " + (tax6 - tax15) + " рублей");
                    } else{
                    System.out.println("Можете выбрать любую систему налога");
                }
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
                }
        System.out.println("Программа завершена!");
    }
     public static int taxRevenues( int revenues) {
         return revenues * 6 / 100;
     }
     public static int taxRevenuesMinusExpenses(int revenues, int expenses) {
        int tax = (revenues - expenses) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;





            }
        }


    }

