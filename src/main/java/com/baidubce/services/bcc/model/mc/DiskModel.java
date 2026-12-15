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

import java.util.List;

/**
 * The model of the disk.
 * It is used by both the request and the response.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DiskModel {

    /**
     * The device name of the disk.
     */
    private String device;

    /**
     * The capacity of the disk in GiB.
     */
    private Integer deviceCapacityInGiB;

    /**
     * The mount point of the disk.
     */
    private String mountPoint;

    /**
     * The partitions of the disk.
     */
    private List<PartitionModel> partitions;
}
