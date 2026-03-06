package com.example.Tasklet.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Data
public class InputRecord {




        private Long id;
        private String tranType;
        private String status;

}
