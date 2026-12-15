/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms.tenants;

import lombok.Data;

@Data
public class TenantConnectionProperties {

    String name;
    String schemaServer;
    String schemaName;
    String schemaServerPort;
    String schemaUsername;
    String schemaPassword;
    String driverClass;
    String jdbcProtocol;
    String jdbcSubProtocol;
    String autoUpdate;
    String poolInitialSize;
    String poolValidationInterval;
    String poolRemoveAbandoned;
    String poolRemoveAbandonedTimeout;
    String poolLogAbandoned;
    String poolAbandonWhenPercentageFull;
    String poolTestOnBorrow;
    String poolMaxActive;
    String poolMinIdle;
    String poolMaxIdle;
    String poolSuspectTimeout;
    String poolTimeBetweenEvictionRunsMillis;
    String poolMinEvictableIdleTimeMillis;
    String deadlockMaxRetries;
    String deadlockMaxRetryInterval;
    String schemaConnectionParameters;
}
