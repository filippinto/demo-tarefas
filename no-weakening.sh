#!/usr/bin/env bash
# no-weakening.sh — falha se o PR enfraquecer testes ou regras para "ficar verde".
# Guião 5: "não remova nem desactive o teste". Guião 7: "não use supressões".
# Uso: ./no-weakening.sh [base]   (por omissão: origin/main)
set -euo pipefail
base="${1:-origin/main}"
git rev-parse --verify --quiet "$base" >/dev/null || { echo "ERRO: '$base' não existe." >&2; exit 2; }
falhou=0

# 1. Linhas acrescentadas em Java que desativam testes ou calam verificações
if git diff "$base"...HEAD -- '*.java' | grep -E '^\+.*(@Disabled|@SuppressWarnings|CHECKSTYLE[: ]*OFF)'; then
  echo "ERRO: o diff desativa testes ou suprime avisos (linhas acima)." >&2
  falhou=1
fi

# 2. Ficheiros de teste apagados
apagados="$(git diff --name-only --diff-filter=D "$base"...HEAD -- src/test)"
if [ -n "$apagados" ]; then
  printf 'ERRO: testes apagados:\n%s\n' "$apagados" >&2
  falhou=1
fi

# 3. Regras alteradas: não bloqueia, mas obriga a olhar com atenção na revisão
if git diff --name-only "$base"...HEAD | grep -qE '^(pom\.xml|config/checkstyle\.xml)$'; then
  echo "AVISO: pom.xml ou config/checkstyle.xml mudaram; confirmem na revisão que nada foi enfraquecido." >&2
fi

[ "$falhou" -eq 0 ] && echo "OK: nenhum teste ou regra foi enfraquecido."
exit "$falhou"
