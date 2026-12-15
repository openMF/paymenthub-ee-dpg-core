/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms.entity.tenant;

import java.sql.Connection;
import java.sql.SQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.AbstractDataSource;
import org.springframework.stereotype.Component;

@Component
public class RoutingDataSource extends AbstractDataSource {

    @Autowired
    private DataSourcePerTenantService dataSourcePerTenantService;

    @Override
    public Connection getConnection() throws SQLException {
        return dataSourcePerTenantService.retrieveDataSource().getConnection();
    }

    @Override
    public Connection getConnection(final String username, final String password) throws SQLException {
        return dataSourcePerTenantService.retrieveDataSource().getConnection(username, password);
    }

}
