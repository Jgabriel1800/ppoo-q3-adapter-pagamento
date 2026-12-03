# Prompts utilizados – Questão 3 – Adapter (Pagamentos)

Ferramenta: **Claude (Anthropic)**.

**Como a IA foi usada nesta questão**

- **01/12/2026, primeira tentativa:** pedimos à IA a solução completa da lista inteira, com o prompt:
  *"Faça essa lista de atividades, pode criar o repositório no meu github para cada questão, faça todas elas
  de acordo com o que a atividade precisa..."*. O código gerado e os nossos ajustes estão no histórico de commits.
- **02/12/2026, do jeito que o enunciado pede:** refizemos o processo pedindo **passo a passo**, e não a
  solução pronta, e perguntando a causa de cada problema que apareceu ao rodar o código. Os prompts abaixo
  são esses, com o texto exato que enviamos e um resumo da resposta da IA. Cada um está ligado à etapa
  (commit) que ele explica.

---

## Prompt 1 – Passo a passo

**Prompt enviado:**
> Me dê um passo a passo para criar um Adapter que faça um objeto MPay ser usado onde se espera PPay, sem alterar nenhuma das duas interfaces.

**Resumo da resposta da IA:**
1. Identificar os papéis: *Target* = `PPay` (o que o novo fornecedor exige), *Adaptee* = `MPay` (o que o site já usa).
2. Criar uma classe que **implementa `PPay`** e recebe um `MPay` no construtor. Esse é o adapter de objeto, por composição, e funciona com qualquer implementação de `MPay`.
3. Em cada método de `PPay`, delegar para o método equivalente de `MPay`.
4. Converter o que for diferente: `Short` ↔ `Integer` no CVV, e mês e ano separados ↔ `"MM/AAAA"` na validade.
5. Não mexer em `MPay`, `MpayImpl` nem `PPay`.
6. Criar a classe de teste com o `testPPay(PPay)` do enunciado, passando um `MpayImpl` dentro do adapter.

**O que fizemos com isso / por que melhora:** Criamos o `MPayToPPayAdapter` e a classe `TestePagamento` seguindo esses passos.

**Commit relacionado:** Etapas 1 e 2

---

## Prompt 2 – Problema encontrado

**Prompt enviado:**
> No adapter, Integer.valueOf(mpay.getCardCVVNo()) lança NullPointerException quando o CVV não foi preenchido. Por quê, e como tratar?

**Resumo da resposta da IA:**
- `getCardCVVNo()` devolve um `Short`, que é um objeto e pode ser `null`. `Integer.valueOf` recebe um `short` primitivo, então o Java faz *unboxing* automático chamando `shortValue()` em `null`, o que causa o `NullPointerException`.
- O setter tem o mesmo problema no sentido contrário (`Integer` nulo → `shortValue()`).
- Tratamento: verificar `null` antes de converter e devolver `null`.
- A IA também apontou um problema parecido na validade: sem mês e ano, a concatenação vira o texto `"null/null"`, que é um dado falso. O setter da validade deve validar o formato.

**O que fizemos com isso / por que melhora:** Tratamos o `null` nos dois sentidos, a validade ausente passou a retornar `null` e o setter valida o formato `MM/AAAA`.

**Commit relacionado:** Etapa 3

---
