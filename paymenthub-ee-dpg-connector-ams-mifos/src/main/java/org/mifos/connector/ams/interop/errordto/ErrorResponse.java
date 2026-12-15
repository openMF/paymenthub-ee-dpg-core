/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.ams.interop.errordto;

import java.util.ArrayList;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ErrorResponse {

    public String developerMessage;
    public String httpStatusCode;
    public String defaultUserMessage;
    public String userMessageGlobalisationCode;
    public ArrayList<FineractError> errors;

}
