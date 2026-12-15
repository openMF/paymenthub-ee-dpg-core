/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.pheedpgimporterrdbms.config;

import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Optional;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@EnableConfigurationProperties
@Configuration
@ConfigurationProperties(prefix = "transfer")
@Data
public class TransferTransformerConfig {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @PostConstruct
    public void setup() {
        if (flows == null) {
            throw new RuntimeException("Invalid configuration, no Transfer transformers configured");
        }
        logger.info("Loaded Transfer transformers for {} flows from configuration", flows.size());
    }

    private List<Flow> flows;

    @Data
    public static class Flow {

        private String name;
        private String direction;
        private String type;
        private List<Transformer> transformers;

    }

    @Data
    public static class Transformer {

        private String field;
        private String variableName;
        private String jsonPath;
        private String constant;
        private String xpath;
    }

    public Optional<Flow> findFlow(String name) {
        return flows.stream().filter(flow -> name.equalsIgnoreCase(flow.getName())).findAny();
    }
}
