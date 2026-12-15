/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@SuppressWarnings({ "HideUtilityClassConstructor" })
public class PhEeDpgImporterRdbmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhEeDpgImporterRdbmsApplication.class, args);
    }

}
