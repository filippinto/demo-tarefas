# AGENTS.md — instruções para agentes de código

Lido automaticamente por OpenCode, Codex e Claude Code. As permissões do OpenCode estão em `opencode.json`.

## Ambiente

- Trabalha sempre **dentro do contentor** (`.devcontainer/`). Não tens nem precisas de credenciais.
- Nunca faças `git push` nem uses `--force`: uma pessoa abre o PR e revê o teu trabalho.

## Comandos

- Validar tudo (obrigatório antes de terminar): `./check.sh`
- Uma classe de testes: `./mvnw -q test -Dtest=NomeDaClasseTest`
- Diagnóstico: saída do Maven, `target/surefire-reports/`, `target/site/jacoco/index.html`

## Código

- Código em `src/main/java/pt/fcul/pes/`; testes no mesmo pacote em `src/test/java/`
  (unitários `*Test`, integração `*IntegrationTest`).
- Tempo e aleatoriedade são injetados (`Clock`, `Random`); nunca `LocalDate.now()` sem argumento.
- Um método que pode não ter resultado devolve `@Nullable` e quem o chama trata o `null`.
- Cada alteração de comportamento traz um teste com asserções relevantes.

## Proibido (a CI verifica)

- Remover, desativar (`@Disabled`) ou enfraquecer testes para passar.
- Suprimir avisos (`@SuppressWarnings`, `CHECKSTYLE:OFF`) ou baixar `jacoco.minimum`.
- Alterar `pom.xml`, `config/checkstyle.xml`, `.github/`, `check.sh` ou este ficheiro sem pedido explícito.

Se uma verificação te parecer errada, **pára e explica porquê** em vez de a contornar.

## Corrigir um bug

1. Escreve primeiro um teste que reproduz o bug (MRE) e confirma que falha.
2. Corrige o código de produção, não o teste.
3. `./check.sh` verde; o teste fica como teste de regressão.

## Definição de pronto

`./check.sh` termina com `BUILD SUCCESS` e escreveste um resumo do que mudou e porquê, para a descrição do PR.
