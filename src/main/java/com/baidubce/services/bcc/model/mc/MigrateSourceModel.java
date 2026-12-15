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
 * The model of the migrate source.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MigrateSourceModel {

    /**
     * The id of the migrate source.
     */
    private String migrateSourceId;

    /**
     * The name of the migrate source.
     */
    private String migrateSourceName;

    /**
     * The status of the migrate source.
     */
    private String status;

    /**
     * The ip of the migrate source.
     */
    private String ip;

    /**
     * The os type of the migrate source.
     */
    private String osType;

    /**
     * The boot mode of the migrate source.
     */
    private String bootMode;

    /**
     * The os arch of the migrate source.
     */
    private String osArch;

    /**
     * The cpu number of the migrate source.
     */
    private Integer migrateSourceCpu;

    /**
     * The memory of the migrate source in GiB.
     */
    private Integer migrateSourceMemoryInGiB;

    /**
     * The id of the last migrate task.
     */
    private String lastTaskId;

    /**
     * The disks of the migrate source.
     */
    private List<DiskModel> migrateSourceDisk;
}
