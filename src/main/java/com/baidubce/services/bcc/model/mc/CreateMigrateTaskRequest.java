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
 * The request for creating the migrate tasks.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateMigrateTaskRequest extends AbstractBceRequest {

    /**
     * The name of the migrate task.
     */
    private String migrateTaskName;

    /**
     * The name prefix of the migrate tasks when creating in batch.
     */
    private String migrateTaskNamePrefix;

    /**
     * The ids of the migrate sources.
     */
    private List<String> migrateSourceIds;

    /**
     * The max bandwidth in Mbps.
     */
    private Integer maxBandwidthInMbps;

    /**
     * The target type, IMAGE or INSTANCE.
     */
    private String targetType;

    /**
     * The id of the target instance.
     */
    private String instanceId;

    /**
     * The region id of the migrate task.
     */
    private String regionId;

    /**
     * The zone name of the migrate task.
     */
    private String zoneName;

    /**
     * The network transmission mode, public or private.
     */
    private String netMode;

    /**
     * The id of the subnet.
     */
    private String subnetId;

    /**
     * The id of the security group.
     */
    private String securityGroupId;

    /**
     * The name of the image.
     */
    private String imageName;

    /**
     * The name prefix of the images when creating in batch.
     */
    private String imageNamePrefix;

    /**
     * The disk configurations of the migrate sources.
     */
    private List<DiskInfo> disks;

    /**
     * Whether to enable the auto incremental sync.
     */
    private Boolean autoIncrementalSync;

    /**
     * The unit of the sync frequency, hour or day.
     */
    private String syncFrequencyUnit;

    /**
     * The period of the sync frequency.
     */
    private Integer syncFrequencyPeriod;

    /**
     * Whether to enable the image inspection.
     */
    private Boolean enableImageInspection;

    /**
     * Whether to send the notification.
     */
    private Boolean sendNotification;

    @Override
    public CreateMigrateTaskRequest withRequestCredentials(BceCredentials credentials) {
        this.setRequestCredentials(credentials);
        return this;
    }
}
