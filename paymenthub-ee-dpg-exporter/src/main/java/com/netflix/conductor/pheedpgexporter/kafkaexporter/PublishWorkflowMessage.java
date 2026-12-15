/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.netflix.conductor.pheedpgexporter.kafkaexporter;

import com.netflix.conductor.model.WorkflowModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PublishWorkflowMessage {

    private final KafkaTemplate<String, WorkflowModel> kafkaTemplate;
    private final String topic;

    public PublishWorkflowMessage(KafkaTemplate<String, WorkflowModel> kafkaTemplate,
            @Value("${exporter.kafka.topic:conductor}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void sendMessage(WorkflowModel model) {
        kafkaTemplate.send(topic, model.getWorkflowId(), model);
    }
}
