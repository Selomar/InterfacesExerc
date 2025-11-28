package model.services;

public class PaypalService implements OnlinePaymentService {

    public double paymentFee(double amount){
        return amount * 0.02;
    }

    double value = 0.0;
    public double interest(double amount, Integer months){
        return amount * 0.01 * months;
    }
}
