/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.netflix.conductor.pheedpgexporter.kafkaexporter;

import com.netflix.conductor.model.TaskModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PublishTaskMessage {

    private final KafkaTemplate<String, TaskModel> kafkaTemplate;
    private final String topic;

    public PublishTaskMessage(KafkaTemplate<String, TaskModel> kafkaTemplate, @Value("${exporter.kafka.topic:conductor}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void sendMessage(TaskModel model) {
        kafkaTemplate.send(topic, model.getTaskId(), model);
    }
}
