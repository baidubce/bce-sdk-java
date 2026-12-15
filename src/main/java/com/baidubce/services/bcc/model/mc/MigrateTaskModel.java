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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * The model of the migrate task.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MigrateTaskModel {

    /**
     * The id of the migrate task.
     */
    private String migrateTaskId;

    /**
     * The name of the migrate task.
     */
    private String migrateTaskName;

    /**
     * The connection status of the migrate task.
     */
    private String connectStatus;

    /**
     * The status of the migrate task.
     */
    private String taskStatus;

    /**
     * The rate of the migrate task.
     */
    private String taskRate;

    /**
     * The completion time of the migrate task.
     */
    private String taskCompletionTime;

    /**
     * The migrate product.
     */
    private String migrateProduct;

    /**
     * The id of the vpc.
     */
    private String vpcId;

    /**
     * The id of the subnet.
     */
    private String subnetId;

    /**
     * The id of the security group.
     */
    private String securityGroupId;

    /**
     * The transitive instance of the migrate task.
     */
    private String transitInstance;

    /**
     * The source ip.
     */
    private String sourceIp;

    /**
     * The destination ip.
     */
    private String destinationIp;

    /**
     * The id of the target instance.
     */
    private String instanceId;

    /**
     * The id of the target image.
     */
    private String imageId;
}
