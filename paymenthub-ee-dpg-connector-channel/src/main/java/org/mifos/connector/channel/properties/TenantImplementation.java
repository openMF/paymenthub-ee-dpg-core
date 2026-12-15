/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.channel.properties;

import java.util.HashMap;

public class TenantImplementation {

    String id;
    HashMap<String, String> flows;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public HashMap<String, String> getFlows() {
        return flows;
    }

    public void setFlows(HashMap<String, String> flows) {
        this.flows = flows;
    }

}
