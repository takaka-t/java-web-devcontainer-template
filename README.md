# java-web-devcontainer-template

Java Servlet / JSP / PostgreSQL で Web アプリケーションを構築する際のプロジェクトテンプレート。

- memo
  - UBI 9.4、Amazon Corretto 8、Servlet API 4.0、Tomcat 9 を前提とする。
  - 本番の RHEL 9.4 に近づけつつ、開発環境では再配布可能な UBI 9.4 をベースイメージとして使用する。
  - `lib/` には WAR に含める依存 JAR、`lib-provided/` にはコンパイル時のみ必要で WAR には含めない JAR を配置する。
  - `application.properties` の DB 接続設定は、環境変数 `DB_URL`、`DB_USER`、`DB_PASSWORD` で上書きできる。
  - `docker-compose.yml` の `name` は各プロジェクトに合わせて変更する。
  - VS Code + Dev Containers での開発のみを想定するため、`docker-compose.yml` には `ports` を記載しない。必要なポートは VS Code の PORTS タブから転送する。
  - `8000` は Tomcat のリモートデバッグ用ポート。VS Code はコンテナ内の Tomcat に接続するため、ホストへの公開は不要。
  - 現在の `/db-health` は DB 接続確認だけでなく、サンプルテーブルの参照も兼ねている。
- todo
  - `/db-health` を接続確認専用にし、サンプルデータ確認用の処理とは責務を分ける。
  - 障害時に `/db-health` が例外メッセージをそのまま返さないようにする。
  - DB の認証情報を `.env` などに分離し、テンプレート内に実値を置かない構成へ見直す。
  - 初期化 SQL を再実行してもサンプルデータが重複しないようにする。
  - Docker build の再現性を高めるため、UBI 9.4 の digest と Corretto 8 RPM のバージョン固定を検討する。
  - テストと `.gitignore` を追加する。

## setup project

1. VS Code でこのプロジェクトを開く。
2. コマンドパレットから `Dev Containers: Reopen in Container` を実行する。
3. コンテナ起動後、WAR を作成する。

```bash
ant war
```

## debug

1. WAR を作成し、Tomcat の ROOT アプリケーションとして配置する。

```bash
ant clean war
rm -rf "$CATALINA_HOME/webapps/ROOT" "$CATALINA_HOME/webapps/ROOT.war"
cp -f dist/app.war "$CATALINA_HOME/webapps/ROOT.war"
```

2. ターミナルで Tomcat をデバッグ起動する。

```bash
catalina.sh jpda run
```

3. VS Code の PORTS タブで `8080` を転送し、表示された転送先ホストポートで以下へアクセスする。

- `http://localhost:<転送先ホストポート>/`
- `http://localhost:<転送先ホストポート>/health`
- `http://localhost:<転送先ホストポート>/db-health`

4. ブレークポイントを有効化したい場合は、VS Code の「実行とデバッグ」から `Attach to Tomcat Remote Debug (8000)` を起動する。

## build

```bash
ant clean war
```

ビルド成果物は `dist/app.war` に出力される。
