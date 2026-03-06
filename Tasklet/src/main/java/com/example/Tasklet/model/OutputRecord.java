package com.example.Tasklet.model;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class OutputRecord {

        private Long id;
        private String tranType;
        private String status;
        private String topic;
        private Long kafkaId;
        private LocalDateTime createddt;
    }

