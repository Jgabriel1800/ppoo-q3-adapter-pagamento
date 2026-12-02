/**
 * Adapter (de objeto): faz um MPay "parecer" um PPay.
 *
 *  - Target  : PPay  (interface que o PayPal exige)
 *  - Adaptee : MPay  (objeto que o site já usa em todo lugar)
 *  - Adapter : esta classe, que implementa PPay e delega para o MPay.
 *
 * Usamos composição (o adapter TEM um MPay) em vez de herança, assim ele
 * funciona com qualquer implementação de MPay e nada no código antigo muda.
 */
public class MPayToPPayAdapter implements PPay {

    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        this.mpay = mpay;
    }

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    // PPay guarda mês e ano juntos; MPay guarda separados -> "MM/AAAA"
    @Override
    public String getCardExpMonthDate() {
        return mpay.getCardExpMonth() + "/" + mpay.getCardExpYear();
    }

    // PPay usa Integer; MPay usa Short
    @Override
    public Integer getCVVNo() {
        return Integer.valueOf(mpay.getCardCVVNo());
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        String[] partes = cardExpMonthDate.split("/");
        mpay.setCardExpMonth(partes[0]);
        mpay.setCardExpYear(partes[1]);
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        mpay.setCardCVVNo(cVVNo.shortValue());
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}
