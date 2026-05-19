package org.productStar;

import java.util.ArrayList;
import java.util.List;

public class DifferentiatedCalculator implements ICalculator {

    private double principal;          // сумма долга
    private double annualInterestRate; // ежегодная процентная ставка
    private int years;                 // срок в годах
    private List<Payment> payments;    // сохранение графика платежей

    @Override
    public void setPrincipal (double principal) { this.principal = principal; }

    @Override
    public void setAnnualInterestRate(double annualInterestRate) { this.annualInterestRate = annualInterestRate; }

    @Override
    public void setYears(int years) {this.years = years; }

    @Override
    public void calculatePayments() {
        double monthlyRate = annualInterestRate / 12 / 100;
        payments = new ArrayList<>();

        double initialPrincipal = principal;
        double principalPayment = initialPrincipal / (years * 12);

        for (int month = 1; month <= years * 12; month++) {

            double interestPayment = principal * monthlyRate;
            principal -= principalPayment;

            payments.add(new Payment(month, principalPayment, interestPayment));
        }

    }
    @Override
    public double getTotalPayment() {
        return payments.stream().mapToDouble(Payment::getTotalPayment).sum();
    }

    @Override
    public double getTotalInterest() {
        return payments.stream().mapToDouble(Payment::getInterestPayment).sum();
    }

    @Override
    public double getTotalOverpayment() {
        return getTotalInterest();
    }

    @Override
    public List<Payment> getPaymentsSchedule() {
        return payments;
    }

}
