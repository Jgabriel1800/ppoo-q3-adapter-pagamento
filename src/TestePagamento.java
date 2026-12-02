/**
 * Demonstra o adapter: um objeto MPay (o que o site já tem) é entregue
 * ao método testPPay, que só aceita PPay (o que o PayPal exige).
 */
public class TestePagamento {

    public static void main(String[] args) {
        // Objeto criado pelo código antigo do site (MercadoPapo)
        MPay mpay = new MpayImpl();
        mpay.setCreditCardNo("4111111111111111");
        mpay.setCustomerName("João Gabriel");
        mpay.setCardExpMonth("09");
        mpay.setCardExpYear("2028");
        mpay.setCardCVVNo((short) 123);
        mpay.setAmount(259.90);

        // O adapter faz o MPay ser aceito onde se espera um PPay
        PPay ppay = new MPayToPPayAdapter(mpay);
        testPPay(ppay);
    }

    // Método de teste exigido no enunciado
    public static void testPPay(PPay pp){
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}
