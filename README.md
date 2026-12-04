# demo-tarefas

Projeto gerado pela Harness de Engenharia de Software (PES, FCUL).

## Começar

1. Abrir a pasta no VS Code → **Reopen in Container** (requer Docker e a extensão Dev Containers).
2. No terminal do contentor: `./check.sh`

## Comandos

| Comando | O que faz |
| --- | --- |
| `./check.sh` | Validação completa (Enforcer, Checkstyle, NullAway, testes, cobertura). O mesmo comando corre na CI. |
| `./mvnw test -Dtest=X` | Corre só a classe de testes `X`. |
| `./no-weakening.sh` | Confirma que nenhum teste ou regra foi enfraquecido em relação à `main`. |

## Processo

Issue → branch → PR (com `Closes #N`) → CI verde + revisão → merge. Cada tag `vX.Y.Z` publica uma release com o jar.
Instruções para agentes em [AGENTS.md](AGENTS.md).
