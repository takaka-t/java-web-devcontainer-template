FROM registry.access.redhat.com/ubi9/ubi:9.4

ARG TOMCAT_VERSION=9.0.118
ARG TOMCAT_SHA512=737367433486757ccd687329d99b1188506cdec57a53a29b415173909c38cdf9da4fc9fd73b8cd17cd0a8def8610ad43bab8e84393dc904a0bd1121da8cab2fc
ARG ANT_VERSION=1.10.17
ARG ANT_SHA512=a96ca6455ec9af5e702df7d1ed5a2ec1cfb381eac3e9a767ecb6be1706e826941045e8fd7ca663ba101bc47bfa18351f540dd27e9e7af57908ac78e65268eee7

RUN dnf install -y --allowerasing \
        coreutils \
        curl-minimal \
        git \
        gzip \
        postgresql \
        procps-ng \
        tar \
    && rpm --import https://yum.corretto.aws/corretto.key \
    && curl -fsSL https://yum.corretto.aws/corretto.repo \
        -o /etc/yum.repos.d/corretto.repo \
    && dnf install -y java-1.8.0-amazon-corretto-devel \
    && dnf clean all \
    && rm -rf /var/cache/dnf

RUN set -eux; \
    curl -fsSL "https://archive.apache.org/dist/ant/binaries/apache-ant-${ANT_VERSION}-bin.tar.gz" \
        -o /tmp/ant.tar.gz; \
    echo "${ANT_SHA512}  /tmp/ant.tar.gz" | sha512sum -c -; \
    mkdir -p /opt/ant; \
    tar -xzf /tmp/ant.tar.gz -C /opt/ant --strip-components=1; \
    rm -f /tmp/ant.tar.gz

RUN set -eux; \
    curl -fsSL "https://archive.apache.org/dist/tomcat/tomcat-9/v${TOMCAT_VERSION}/bin/apache-tomcat-${TOMCAT_VERSION}.tar.gz" -o /tmp/tomcat.tar.gz; \
    echo "${TOMCAT_SHA512}  /tmp/tomcat.tar.gz" | sha512sum -c -; \
    mkdir -p /opt/tomcat; \
    tar -xzf /tmp/tomcat.tar.gz -C /opt/tomcat --strip-components=1; \
    rm -f /tmp/tomcat.tar.gz; \
    chmod +x /opt/tomcat/bin/*.sh; \
    rm -rf /opt/tomcat/webapps/*

ENV JAVA_HOME=/usr/lib/jvm/java-1.8.0-amazon-corretto
ENV ANT_HOME=/opt/ant
ENV CATALINA_HOME=/opt/tomcat
ENV PATH=${JAVA_HOME}/bin:${ANT_HOME}/bin:${CATALINA_HOME}/bin:${PATH}

RUN java -version \
    && javac -version \
    && ant -version \
    && catalina.sh version
