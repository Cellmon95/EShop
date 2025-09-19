public class Payment {

    private PaymentMethod paymentMethod;
    private String cardNumber;
    private String CVV;

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCVV() {
        return CVV;
    }

    public void setCVV(String CVV) {
        this.CVV = CVV;
    }

    public Payment(PaymentMethod paymentMethod, String cardNumber, String CVV) {
        this.paymentMethod = paymentMethod;
        this.cardNumber = cardNumber;
        this.CVV = CVV;
    }
}
