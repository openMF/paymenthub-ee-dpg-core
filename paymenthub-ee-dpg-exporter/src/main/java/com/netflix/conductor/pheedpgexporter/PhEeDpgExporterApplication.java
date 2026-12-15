/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.netflix.conductor.pheedpgexporter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@SuppressWarnings({ "HideUtilityClassConstructor" })
public class PhEeDpgExporterApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhEeDpgExporterApplication.class, args);
    }

}
