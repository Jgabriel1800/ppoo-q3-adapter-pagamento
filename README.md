# Questão 3 – Pagamentos (Padrão Adapter)

Lista Avaliativa II – Padrões de Projetos Orientados a Objetos.

**Problema:** o site trabalha com objetos `MPay` (fornecedor MercadoPapo), mas o novo
fornecedor (PayPal) só aceita objetos `PPay`. Não podemos alterar as ~100 classes que usam
`MPay` nem a API de terceiros. As interfaces são incompatíveis.

**Padrão:** Adapter.

Os arquivos `MPay.java`, `MpayImpl.java` e `PPay.java` vieram do `pagamento.zip` e **não foram alterados**.
