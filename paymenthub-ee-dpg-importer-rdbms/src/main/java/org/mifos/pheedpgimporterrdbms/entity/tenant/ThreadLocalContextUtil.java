/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms.entity.tenant;

import javax.sql.DataSource;
import org.springframework.util.Assert;

public final class ThreadLocalContextUtil {

    private ThreadLocalContextUtil() {}

    private static final ThreadLocal<DataSource> tenantcontext = new ThreadLocal<>();

    public static void setTenant(final DataSource dataSource) {
        Assert.notNull(dataSource, "tenant dataSource cannot be null");
        tenantcontext.set(dataSource);
    }

    public static DataSource getTenant() {
        return tenantcontext.get();
    }

    public static void clear() {
        tenantcontext.remove();
    }
}
