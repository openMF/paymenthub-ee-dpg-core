/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.channel.properties;

import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "bpmns")
public class TenantImplementationProperties {

    List<TenantImplementation> tenants;

    public List<TenantImplementation> getTenants() {
        return tenants;
    }

    public void setTenants(List<TenantImplementation> tenants) {
        this.tenants = tenants;
    }

}
