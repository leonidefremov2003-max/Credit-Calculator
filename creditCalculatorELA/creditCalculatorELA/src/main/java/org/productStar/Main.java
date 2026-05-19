package org.productStar;

import java.util.Scanner;

public class Main {

    static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Некорректный ввод. Пожалуйста, введите число.");
                scanner.next();
            }
        }
    }

    static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("Некорректный ввод. Пожалуйста, введите целое число.");
                scanner.next();
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));

        double principal = readDouble(scanner, "Введите сумму долга: ");
        int years = readInt(scanner, "Введите срок кредита в годах: ");
        double annualInterestRate = readDouble(scanner, "Введите процентную ставку: ");

        int paymentTape = readInt(scanner, "Выберите вид платежа (1 - аннуитетный, 2 - дифференцированный): ");

        ICalculator calculator;



        if (paymentTape == 1) {
            double downPayment = readDouble(scanner, "Введите первоначальный взнос, если такого не имеется просто введите - 0 :");
            if (downPayment == 0) {
                calculator = new AnnuityCalculator();
            } else {
                AnnuityCalculatorWithDiscount calcWithDiscount = new AnnuityCalculatorWithDiscount();
                calcWithDiscount.setDiscount(downPayment);
                calculator = calcWithDiscount;
            }
        } else if (paymentTape == 2) {
            calculator = new DifferentiatedCalculator();
        } else {
            System.out.println("Вы ввели неверную цифру вида платежа. Программа завершена.");
            return;
        }


        calculator.setPrincipal(principal);
        calculator.setAnnualInterestRate(annualInterestRate);
        calculator.setYears(years);

        calculator.calculatePayments();

        printSchedule(calculator);
    }
        private static void printSchedule(ICalculator calculator) {
            System.out.println("График платежей: ");
        for (Payment payment : calculator.getPaymentsSchedule()) {
            System.out.printf("Месяц: %d, Платеж по основному долгу: %.2f, Процентный платеж: %.2f, Общий платеж: %.2f%n",
                    payment.getMonth(), payment.getPrincipalPayment(), payment.getInterestPayment(), payment.getTotalPayment());
        }

            if (calculator instanceof IDiscount) {
                System.out.printf("Скидка (первоначальный взнос): %.2f%n", ((IDiscount) calculator).getTotalDiscount());
            }
            System.out.printf("Общая сумма выплат: %.2f%n" , calculator.getTotalPayment());
            System.out.printf("Общая сумма процентов: %.2f%n", calculator.getTotalInterest());
            System.out.printf("Общая сумма переплат: %.2f%n", calculator.getTotalOverpayment());

    }

}
