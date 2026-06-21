# lib

WAR に含める依存 JAR を配置します。

このテンプレートでは Maven / Gradle / Ivy を使わないため、必要な JAR はこのディレクトリに配置し、リポジトリにコミットします。

## 必要な JAR

- postgresql-42.7.11.jar

## 注意

このディレクトリの JAR は WAR の `WEB-INF/lib` に含まれます。
Servlet API など、Tomcat が提供する JAR は `lib-provided/` に配置してください。