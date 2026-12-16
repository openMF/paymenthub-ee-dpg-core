/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms;

import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.utility.MountableFile;

/**
 * Starts a MySQL container with one database per tenant (tenants, gorilla, lion) and the importer tables, then points
 * the tenant and core datasource properties at it. Import it with {@code @Import(PhTestConfiguration.class)}.
 */
@TestConfiguration(proxyBeanMethods = false)
class PhTestConfiguration {

    public static final String MYSQL_IMAGE = "mysql:8.4";
    public static final String USERNAME = "mifos";
    public static final String PASSWORD = "password";

    private static final String INIT_SCRIPT_PROPERTY = "importer.test.mysql.init-script";
    private static final String INIT_SCRIPT_RELATIVE_PATH = "docker/operationsmysql/init-importer-schemas.sh";

    @Bean
    MySQLContainer<?> mysqlContainer() {
        // MySQLContainer sets MYSQL_ROOT_PASSWORD to the user password; the init script needs it and MYSQL_USER
        return new MySQLContainer<>(DockerImageName.parse(MYSQL_IMAGE)).withDatabaseName("tenants").withUsername(USERNAME)
                .withPassword(PASSWORD).withEnv("IMPORTER_DB_SCHEMAS", "tenants gorilla lion").withCopyFileToContainer(
                        MountableFile.forHostPath(initScript(), 0755), "/docker-entrypoint-initdb.d/10-importer-schemas.sh");
    }

    @Bean
    DynamicPropertyRegistrar mysqlProperties(MySQLContainer<?> mysql) {
        return registry -> {
            registry.add("TENANTS_DB_HOST", mysql::getHost);
            registry.add("TENANTS_DB_PORT", () -> mysql.getMappedPort(MySQLContainer.MYSQL_PORT));
            registry.add("TENANTS_DB_USERNAME", mysql::getUsername);
            registry.add("TENANTS_DB_PASSWORD", mysql::getPassword);
            registry.add("DATASOURCE_CORE_HOST", mysql::getHost);
            registry.add("DATASOURCE_CORE_PORT", () -> mysql.getMappedPort(MySQLContainer.MYSQL_PORT));
            registry.add("DATASOURCE_CORE_USERNAME", mysql::getUsername);
            registry.add("DATASOURCE_CORE_PASSWORD", mysql::getPassword);
        };
    }

    private static Path initScript() {
        String configured = System.getProperty(INIT_SCRIPT_PROPERTY);
        if (configured != null) {
            return Path.of(configured);
        }
        // fallback for IDE runs: working directory is either the module or the repository root
        Path fromModule = Path.of("..", INIT_SCRIPT_RELATIVE_PATH);
        return Files.exists(fromModule) ? fromModule : Path.of(INIT_SCRIPT_RELATIVE_PATH);
    }
}
