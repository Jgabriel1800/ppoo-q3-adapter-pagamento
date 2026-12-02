# Uso de IA nesta questão – Adapter (Pagamentos)

A lista exige o uso de IA e a documentação de todo o uso. Ferramenta usada: **Claude (Anthropic)**,
em 01/12/2026. Cada passo proposto pela IA corresponde a um commit, listado na tabela abaixo.

## Prompt utilizado

> Faça essa lista de atividades, pode criar o repositório no meu github para cada questão, faça todas
> elas de acordo com o que a atividade precisa. Além de fazer tudo preciso que crie um script para eu e
> meu amigo David explicar as modificações que foram feitas e mandar para o professor.

(Anexos enviados junto: `Lista_Avaliativa_II.pdf` e `pagamento.zip`.)

## Passo a passo proposto pela IA (1 commit por passo)

| Passo | O que a IA propôs | Commit |
|---|---|---|
| 1 | Criar um adapter de objeto que implementa `PPay` e recebe um `MPay` no construtor | Etapa 1 |
| 2 | Criar a classe de teste com `testPPay` exatamente como no enunciado | Etapa 2 |

## O que não serviu totalmente e como ajustamos

| Proposta inicial | Por que não serviu totalmente | Ajuste e por que melhora | Commit |
|---|---|---|---|
| `Integer.valueOf(mpay.getCardCVVNo())` | Com CVV não preenchido, o unboxing de `null` lança `NullPointerException` | Converter verificando `null` nos dois sentidos | Etapa 3 |
| `mês + "/" + ano` | Sem validade, retornava o texto `"null/null"`, um dado falso | Retornar `null` quando faltar mês ou ano | Etapa 3 |
| `split("/")` sem validação | Formato errado quebrava com `ArrayIndexOutOfBoundsException` sem explicação | Validar e lançar `IllegalArgumentException` com mensagem clara | Etapa 3 |

## Como verificamos

Compilamos e executamos o programa após cada etapa (`javac -d out src/*.java` e `java -cp out Main`),
conferindo a saída com o que o enunciado pede.
