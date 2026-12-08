# Estende a imagem oficial do Dev Container (Java 25) e adiciona o Maven,
# que não vem incluído nessa imagem.
FROM mcr.microsoft.com/devcontainers/java:25-bookworm

USER root

ARG MAVEN_VERSION=3.9.16

# Instala o Maven a partir do arquivo oficial e valida a instalação no build.
# Usamos o archive.apache.org porque ele mantém todas as versões (link estável).
RUN curl -fsSL "https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz" \
    | tar -xz -C /opt \
    && ln -s "/opt/apache-maven-${MAVEN_VERSION}" /opt/maven \
    && ln -s /opt/maven/bin/mvn /usr/local/bin/mvn \
    && mvn -version

ENV MAVEN_HOME=/opt/maven
ENV PATH="${MAVEN_HOME}/bin:${PATH}"

USER vscode
