# Ambiente de desenvolvimento reproduzível e isolado (guião 2).
# A mesma imagem serve a pessoa e o agente. A CI usa a mesma versão de Java (21).
FROM eclipse-temurin:21-jdk-noble

# Ferramentas: git, pre-commit (via pipx), shellcheck e curl (para instalar o agente).
# Nenhuma credencial entra na imagem.
RUN apt-get update \
 && apt-get install -y --no-install-recommends git pipx shellcheck curl ca-certificates \
 && rm -rf /var/lib/apt/lists/*

# Utilizador sem privilégios: nem a pessoa nem o agente trabalham como root.
# UID 1000 = o do utilizador no WSL/Linux, para poder escrever nos ficheiros montados.
# A imagem base já traz um utilizador "ubuntu" com esse UID, por isso é removido primeiro.
RUN userdel --remove ubuntu \
 && useradd --create-home --uid 1000 --shell /bin/bash dev \
 && mkdir -p /home/dev/.m2 \
 && chown dev:dev /home/dev/.m2
USER dev
ENV PATH="/home/dev/.local/bin:${PATH}"
RUN pipx install pre-commit

WORKDIR /workspace
