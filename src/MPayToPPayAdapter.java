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
    // AJUSTE: se mês/ano não foram informados, a versão da IA devolvia o
    // texto "null/null". Devolver null deixa claro que o dado não existe.
    @Override
    public String getCardExpMonthDate() {
        if (mpay.getCardExpMonth() == null || mpay.getCardExpYear() == null) {
            return null;
        }
        return mpay.getCardExpMonth() + "/" + mpay.getCardExpYear();
    }

    // PPay usa Integer; MPay usa Short
    // AJUSTE: Integer.valueOf(short) faz unboxing do Short; se o CVV não foi
    // preenchido (null), a versão da IA lançava NullPointerException.
    @Override
    public Integer getCVVNo() {
        Short cvv = mpay.getCardCVVNo();
        return cvv == null ? null : cvv.intValue();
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
        // AJUSTE: valida o formato antes de separar; com "092028" a versão
        // da IA quebrava com ArrayIndexOutOfBoundsException sem explicar.
        String[] partes = cardExpMonthDate == null ? new String[0] : cardExpMonthDate.split("/");
        if (partes.length != 2) {
            throw new IllegalArgumentException("Validade deve estar no formato MM/AAAA: " + cardExpMonthDate);
        }
        mpay.setCardExpMonth(partes[0].trim());
        mpay.setCardExpYear(partes[1].trim());
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        // AJUSTE: mesmo problema de null (unboxing) no sentido contrário
        mpay.setCardCVVNo(cVVNo == null ? null : cVVNo.shortValue());
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}
