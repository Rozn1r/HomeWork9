//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    public static void main(String[] args) {

        // Задача 1: Статистика выплат авторам
        System.out.println("=== Задача 1: Статистика выплат авторам ===");
        int[] inputArray1 = {15000, 22000, 18000, 25000, 19000};
        double[] outputArray1 = new double[4]; // [сумма, максимум, минимум, среднее]

        double sum = 0;
        double max = inputArray1[0];
        double min = inputArray1[0];

        for (int payment : inputArray1) {
            sum += payment;
            if (payment > max) max = payment;
            if (payment < min) min = payment;
        }

        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = sum / inputArray1.length;

        System.out.print("inputArray1: ");
        for (int value : inputArray1) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.print("outputArray1: ");
        for (double value : outputArray1) {
            System.out.print(String.format("%.2f", value) + " ");
        }
        System.out.println("\n");

        // Задача 2: Расчет налога 13%
        System.out.println("=== Задача 2: Расчет налога 13% ===");
        int[] inputArray2 = {50000, 75000, 60000, 80000, 55000};
        double[] outputArray2 = new double[inputArray2.length];

        int index2 = 0;
        for (int salary : inputArray2) {
            outputArray2[index2++] = salary * 0.13;
        }

        System.out.print("inputArray2: ");
        for (int value : inputArray2) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.print("outputArray2: ");
        for (double value : outputArray2) {
            System.out.print(String.format("%.2f", value) + " ");
        }
        System.out.println("\n");

        // Задача 3: Бонусы выше 5000 ₽
        System.out.println("=== Задача 3: Бонусы выше 5000 ₽ ===");
        int[] inputArray3 = {3000, 7000, 4500, 8500, 6000};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        int index3 = 0;
        for (int bonus : inputArray3) {
            outputArray3[index3++] = bonus > 5000;
        }

        System.out.print("inputArray3: ");
        for (int value : inputArray3) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.print("outputArray3: ");
        for (boolean value : outputArray3) {
            System.out.print(value + " ");
        }
        System.out.println("\n");

        // Задача 4: Проверка просрочек платежей
        System.out.println("=== Задача 4: Проверка просрочек платежей ===");
        int[] inputArray4 = {1500, 2000, -500, 3000, 2500};
        boolean outputArray4 = true; // изначально считаем, что просрочек нет

        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4 = false;
                break; // прерываем цикл при первой же просрочке
            }
        }

        System.out.print("inputArray4: ");
        for (int value : inputArray4) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.println("outputArray4: " + outputArray4);
        System.out.println();

        // Задача 5: Подсчет рентабельных месяцев
        System.out.println("=== Задача 5: Подсчет рентабельных месяцев ===");
        int[] inputArray5 = {50000, -20000, 75000, 30000, -10000};
        int outputArray5 = 0;

        for (int profit : inputArray5) {
            if (profit > 0) {
                outputArray5++;
            }
        }

        System.out.print("inputArray5: ");
        for (int value : inputArray5) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.println("outputArray5: " + outputArray5);
    }
}