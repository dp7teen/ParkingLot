package com.dp.models;

import com.dp.strategies.paymentStrategies.PaymentStrategy;

import java.util.Date;
import java.util.List;

public class Billing extends BaseModel{
    private Date exitTime;
    private double amount;
    private Token token;
    private Operator operator;
    private List<PaymentStrategy> payments;

    public Billing() {
    }

    public Date getExitTime() {
        return exitTime;
    }

    public void setExitTime(Date exitTime) {
        this.exitTime = exitTime;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Token getToken() {
        return token;
    }

    public void setToken(Token token) {
        this.token = token;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public List<PaymentStrategy> getPayments() {
        return payments;
    }

    public void setPayments(List<PaymentStrategy> payments) {
        this.payments = payments;
    }
}
