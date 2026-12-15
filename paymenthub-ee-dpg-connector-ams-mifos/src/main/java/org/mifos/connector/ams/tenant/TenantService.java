/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.ams.tenant;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.ws.rs.core.HttpHeaders;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.ProducerTemplate;
import org.mifos.connector.ams.properties.Tenant;
import org.mifos.connector.ams.properties.TenantProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
// @ConditionalOnExpression("${ams.local.enabled}")
public class TenantService {

    public static final String X_TENANT_IDENTIFIER_HEADER = "X-Tenant-Identifier";
    public static final String USER_HEADER = "User";
    public static final String FINERACT_PLATFORM_TENANT_ID_HEADER = "Fineract-Platform-TenantId";

    private ProducerTemplate producerTemplate;

    @Autowired
    private TenantProperties tenantProperties;

    @Value("${ams.local.version}")
    private String amsLocalVersion;

    private final Map<String, CachedTenantAuth> cachedTenantAuths = new ConcurrentHashMap<>();

    public Map<String, Object> getHeaders(String tenantName) {
        log.info("Getting headers for tenant: {}", tenantName);
        Tenant tenant = tenantProperties.getTenant(tenantName);
        Map<String, Object> headers = new HashMap<>();

        if ("1.2".equals(amsLocalVersion)) {
            headers.put(FINERACT_PLATFORM_TENANT_ID_HEADER, tenantName);
        } else if ("cn".equals(amsLocalVersion)) {
            headers.put(X_TENANT_IDENTIFIER_HEADER, tenantName);
            headers.put(USER_HEADER, tenant.getUser());
        } else {
            throw new RuntimeException("Unsupported Fineract version: " + amsLocalVersion);
        }

        headers.put(HttpHeaders.AUTHORIZATION, getTenantAuthData(tenant).getToken());

        return headers;
    }

    private CachedTenantAuth getTenantAuthData(Tenant tenant) {
        CachedTenantAuth cachedTenantAuth = cachedTenantAuths.get(tenant.getName());
        if (cachedTenantAuth == null || isAccessTokenExpired(cachedTenantAuth.getAccessTokenExpiration())) {
            cachedTenantAuth = login(tenant);
            cachedTenantAuths.put(tenant.getName(), cachedTenantAuth);
        }
        return cachedTenantAuth;
    }

    private CachedTenantAuth login(Tenant tenant) {
        String tenantAuthtype = tenant.getAuthtype();
        if ("1.2".equals(amsLocalVersion) && "basic".equals(tenantAuthtype)) {
            return new CachedTenantAuth("Basic "
                    + Base64.getEncoder().encodeToString((tenant.getUser() + ":" + tenant.getPassword()).getBytes(StandardCharsets.UTF_8)),
                    null);
        } else if ("1.2".equals(amsLocalVersion) && "oauth".equals(tenantAuthtype)) {
            // TODO implement
            throw new RuntimeException("Unsupported authType: " + tenantAuthtype + ", for local fsp version: " + amsLocalVersion
                    + ", for tenant: " + tenant.getName());
        } else {
            throw new RuntimeException("Unsupported authType: " + tenantAuthtype + ", for local fsp version: " + amsLocalVersion
                    + ", for tenant: " + tenant.getName());
        }
    }

    private boolean isAccessTokenExpired(Date accessTokenExpiration) {
        if (accessTokenExpiration == null) { // basic is stateless and has no expiration
            return false;
        }

        Date fiveMinsFromNow = new Date(System.currentTimeMillis() + 300 * 1000);
        return accessTokenExpiration.before(fiveMinsFromNow);
    }
}
