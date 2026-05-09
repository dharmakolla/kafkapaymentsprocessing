package com.llyods.payments.producer;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
class PaymentRequest {
    private String debitAccountId;
    private String creditAccountId;
    private Double amount;
    private String currency;
	public String getDebitAccountId() {
		return debitAccountId;
	}
	public void setDebitAccountId(String debitAccountId) {
		this.debitAccountId = debitAccountId;
	}
	public String getCreditAccountId() {
		return creditAccountId;
	}
	public void setCreditAccountId(String creditAccountId) {
		this.creditAccountId = creditAccountId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
    
    
}

@Data
@AllArgsConstructor
class PaymentEvent {
    private String paymentId;
    private String debitAccountId;
    private String creditAccountId;
    private Double amount;
	public PaymentEvent(String paymentId2, String debitAccountId2, String creditAccountId2, Double amount2) {
		this.paymentId = paymentId2;
		this.debitAccountId = debitAccountId2;
		this.creditAccountId = creditAccountId2;
		this.amount = amount2;
	}
	public String getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	public String getDebitAccountId() {
		return debitAccountId;
	}
	public void setDebitAccountId(String debitAccountId) {
		this.debitAccountId = debitAccountId;
	}
	public String getCreditAccountId() {
		return creditAccountId;
	}
	public void setCreditAccountId(String creditAccountId) {
		this.creditAccountId = creditAccountId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
    
    
}
