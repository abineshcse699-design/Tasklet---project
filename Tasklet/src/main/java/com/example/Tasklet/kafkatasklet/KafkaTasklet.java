package com.example.Tasklet.kafkatasklet;
import com.example.Tasklet.model.InputRecord;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class KafkaTasklet implements Tasklet {

    private final JdbcTemplate jdbcTemplate;
    private final KafkaTemplate<String, InputRecord> kafkaTemplate;

    public KafkaTasklet(JdbcTemplate jdbcTemplate,
                        KafkaTemplate<String, InputRecord> kafkaTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public RepeatStatus execute(StepContribution contribution,
                                ChunkContext chunkContext) {

        List<InputRecord> records = jdbcTemplate.query(
                "SELECT id, tran_type, status FROM input_tasklet WHERE ispublished = 0",
                (rs, rowNum) -> {
                    InputRecord input = new InputRecord();
                    input.setId(rs.getLong("id"));
                    input.setTranType(rs.getString("tran_type"));
                    input.setStatus(rs.getString("status"));
                    return input;
                });

        for (InputRecord record : records) {

            kafkaTemplate.send("input-topic",
                    record.getId().toString(),
                    record);

            System.out.println("Sent to Kafka: " + record);

            jdbcTemplate.update(
                    "UPDATE input_tasklet SET ispublished = 1 WHERE id = ?",
                    record.getId());
        }

        return RepeatStatus.FINISHED;
    }
}