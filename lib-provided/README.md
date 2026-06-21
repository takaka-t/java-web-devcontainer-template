# lib-provided

コンパイル時には必要ですが、WAR には含めない JAR を配置します。

## 必要な JAR

- javax.servlet-api-4.0.1.jar

## 注意

このディレクトリの JAR は Ant のコンパイルクラスパスには含めますが、WAR の `WEB-INF/lib` には含めません。

Tomcat が提供する Servlet API を WAR に含めると、実行時に競合する可能性があるためです。