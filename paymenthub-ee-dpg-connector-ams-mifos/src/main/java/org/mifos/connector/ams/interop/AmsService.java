/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.ams.interop;

import org.apache.camel.Exchange;
import org.springframework.stereotype.Service;

@Service
public interface AmsService {

    void getExternalAccount(Exchange e);

    void sendTransfer(Exchange e);

}
