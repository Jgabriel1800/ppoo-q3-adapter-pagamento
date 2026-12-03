# Questão 3 – Pagamentos (Padrão Adapter)

Lista Avaliativa II – Padrões de Projetos Orientados a Objetos.

**Problema:** o site trabalha com objetos `MPay` (fornecedor MercadoPapo), mas o novo
fornecedor (PayPal) só aceita objetos `PPay`. Não podemos alterar as ~100 classes que usam
`MPay` nem a API de terceiros. As interfaces são incompatíveis.

**Padrão:** Adapter.

Os arquivos `MPay.java`, `MpayImpl.java` e `PPay.java` vieram do `pagamento.zip` e **não foram alterados**.

## Como executar

```bash
javac -d out src/*.java
java -cp out TestePagamento
```

## Estrutura (papéis do padrão Adapter)

| Papel | Classe |
|---|---|
| **Target** (interface esperada) | `PPay` |
| **Adaptee** (classe existente) | `MPay` / `MpayImpl` |
| **Adapter** | `MPayToPPayAdapter` — implementa `PPay` e delega para um `MPay` |
| **Client** | `TestePagamento.testPPay(PPay)` |

## Mapeamento dos métodos

| PPay | MPay |
|---|---|
| `getCustCardNo()` | `getCreditCardNo()` |
| `getCardOwnerName()` | `getCustomerName()` |
| `getCardExpMonthDate()` | `getCardExpMonth()` + "/" + `getCardExpYear()` |
| `getCVVNo()` (`Integer`) | `getCardCVVNo()` (`Short`) |
| `getTotalAmount()` | `getAmount()` |

A evolução completa está no histórico de commits. Os prompts usados com a IA estão em [prompts.md](prompts.md).
