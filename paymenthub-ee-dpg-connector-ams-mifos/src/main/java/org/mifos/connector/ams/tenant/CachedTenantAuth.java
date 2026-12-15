/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.ams.tenant;

import java.util.Date;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class CachedTenantAuth {

    private final String token;
    private final Date accessTokenExpiration;

    public CachedTenantAuth(String token, Date accessTokenExpiration) {
        this.token = token;
        this.accessTokenExpiration = accessTokenExpiration;
    }
}
