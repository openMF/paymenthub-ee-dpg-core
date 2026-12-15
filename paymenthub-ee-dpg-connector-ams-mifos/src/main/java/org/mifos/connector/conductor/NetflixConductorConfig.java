/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package org.mifos.connector.conductor;

import com.netflix.conductor.client.automator.TaskRunnerConfigurer;
import com.netflix.conductor.client.http.TaskClient;
import com.netflix.conductor.client.http.WorkflowClient;
import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import org.mifos.connector.conductor.workers.BlockFunds;
import org.mifos.connector.conductor.workers.BookFunds;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NetflixConductorConfig {

    @Value("${conductor.server.host}")
    private String uri;

    @Autowired
    BlockFunds blockFunds;

    @Autowired
    BookFunds bookFunds;

    @PostConstruct
    public void netflixConfig() {
        TaskClient taskClient = new TaskClient();
        taskClient.setRootURI(uri);

        // ideally the thread count should be number of workers
        int threadCount = 2;

        blockFunds.setTaskDefName("block_funds");

        bookFunds.setTaskDefName("book_funds");

        TaskRunnerConfigurer configurer = new TaskRunnerConfigurer.Builder(taskClient, Arrays.asList(blockFunds, bookFunds))
                .withThreadCount(threadCount).build();

        configurer.init();
    }

    @Bean
    WorkflowClient workflowClient() {
        return new WorkflowClient();
    }
}
