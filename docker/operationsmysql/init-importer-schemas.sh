#!/bin/sh
# Runs once, on the first start of the operationsmysql container (empty data volume), from
# /docker-entrypoint-initdb.d. Creates one database per importer tenant schema plus the tables the
# importer writes to (mirrors the JPA entities Transfer, Variable and Task).
#
# Env (set in compose.yml):
#   IMPORTER_DB_SCHEMAS  space-separated database names (default: "tenants gorilla lion")
#   MYSQL_USER           application user created by the mysql image; gets full rights on the schemas
#   MYSQL_ROOT_PASSWORD  used to run the statements
set -eu

SCHEMAS="${IMPORTER_DB_SCHEMAS:-tenants gorilla lion}"

for db in $SCHEMAS; do
  echo "init-importer-schemas: creating database '$db'"
  mysql -uroot -p"$MYSQL_ROOT_PASSWORD" <<EOSQL
CREATE DATABASE IF NOT EXISTS \`$db\` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
GRANT ALL PRIVILEGES ON \`$db\`.* TO '$MYSQL_USER'@'%';

USE \`$db\`;

CREATE TABLE IF NOT EXISTS transfers (
  WORKFLOW_INSTANCE_KEY  VARCHAR(255) NOT NULL,
  TRANSACTION_ID         VARCHAR(255),
  STARTED_AT             DATETIME(6),
  COMPLETED_AT           DATETIME(6),
  status                 VARCHAR(32),
  STATUS_DETAIL          TEXT,
  PAYEE_DFSP_ID          VARCHAR(255),
  PAYEE_PARTY_ID         VARCHAR(255),
  PAYEE_PARTY_ID_TYPE    VARCHAR(255),
  PAYEE_FEE              DECIMAL(19, 4),
  PAYEE_FEE_CURRENCY     VARCHAR(16),
  PAYEE_QUOTE_CODE       VARCHAR(255),
  PAYER_DFSP_ID          VARCHAR(255),
  PAYER_PARTY_ID         VARCHAR(255),
  PAYER_PARTY_ID_TYPE    VARCHAR(255),
  PAYER_FEE              DECIMAL(19, 4),
  PAYER_FEE_CURRENCY     VARCHAR(16),
  PAYER_QUOTE_CODE       VARCHAR(255),
  amount                 DECIMAL(19, 4),
  currency               VARCHAR(16),
  direction              VARCHAR(32),
  error_information      TEXT,
  BATCH_ID               VARCHAR(255),
  ENDTOENDIDENTIFICATION VARCHAR(255),
  RECALL_STATUS          VARCHAR(255),
  RECALL_DIRECTION       VARCHAR(255),
  PAYMENT_STATUS         VARCHAR(255),
  CLIENTCORRELATIONID    VARCHAR(255),
  SUB_BATCH_ID           VARCHAR(255),
  PRIMARY KEY (WORKFLOW_INSTANCE_KEY),
  KEY idx_transfers_transaction_id (TRANSACTION_ID),
  KEY idx_transfers_batch_id (BATCH_ID)
);

CREATE TABLE IF NOT EXISTS variables (
  WORKFLOW_INSTANCE_KEY VARCHAR(255) NOT NULL,
  NAME                  VARCHAR(255) NOT NULL,
  WORKFLOW_KEY          BIGINT,
  TIMESTAMP             BIGINT,
  VALUE                 LONGTEXT,
  PRIMARY KEY (WORKFLOW_INSTANCE_KEY, NAME)
);

CREATE TABLE IF NOT EXISTS tasks (
  ID                    BIGINT NOT NULL AUTO_INCREMENT,
  WORKFLOW_KEY          BIGINT,
  WORKFLOW_INSTANCE_KEY VARCHAR(255),
  TIMESTAMP             BIGINT,
  INTENT                VARCHAR(255),
  RECORD_TYPE           VARCHAR(255),
  TYPE                  VARCHAR(255),
  ELEMENT_ID            VARCHAR(255),
  PRIMARY KEY (ID),
  KEY idx_tasks_workflow_instance_key (WORKFLOW_INSTANCE_KEY)
);
EOSQL
done

mysql -uroot -p"$MYSQL_ROOT_PASSWORD" -e "FLUSH PRIVILEGES;"
echo "init-importer-schemas: done ($SCHEMAS)"
