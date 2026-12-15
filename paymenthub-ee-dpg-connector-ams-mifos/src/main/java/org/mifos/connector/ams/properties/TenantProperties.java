/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.ams.properties;

import java.util.ArrayList;
import java.util.List;
import org.mifos.connector.ams.tenant.TenantNotExistException;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "ams.local")
public class TenantProperties {

    private List<Tenant> tenants = new ArrayList<>();

    public TenantProperties() {}

    public List<Tenant> getTenants() {
        return tenants;
    }

    public void setTenants(List<Tenant> tenants) {
        this.tenants = tenants;
    }

    public Tenant getTenant(String name) {
        return getTenants().stream().filter(t -> t.getName().equals(name)).findFirst()
                .orElseThrow(() -> new TenantNotExistException("Tenant with name: " + name + ", not configuerd!"));
    }
}
