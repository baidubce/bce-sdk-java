/*
 * Copyright (c) 2025 Baidu.com, Inc. All Rights Reserved
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */
package com.baidubce.services.bcc.model.mc;

import com.baidubce.auth.BceCredentials;
import com.baidubce.model.AbstractBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

/**
 * The request for finishing the incremental migration.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinishIncrementalMigrateRequest extends AbstractBceRequest {

    /**
     * The ids of the migrate tasks.
     */
    private List<String> migrateTaskIds;

    /**
     * Whether this is the last sync. It decides whether the task goes to the last syncing state
     * or the sync finished state.
     */
    private boolean lastSync;

    @Override
    public FinishIncrementalMigrateRequest withRequestCredentials(BceCredentials credentials) {
        this.setRequestCredentials(credentials);
        return this;
    }
}
