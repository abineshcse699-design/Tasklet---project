package com.example.Tasklet.consumer;
import com.example.Tasklet.model.InputRecord;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final JdbcTemplate jdbcTemplate;

    public KafkaConsumerService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @KafkaListener(topics = "input-topic", groupId = "batch-group")
    public void consume(InputRecord record) {

        try {

            jdbcTemplate.update(
                    "INSERT INTO output_tasklet (id,trantype,status,topic,kafkaid,createddt) VALUES (?,?,?,?,?,CURRENT_TIMESTAMP)",
                    record.getId(),
                    record.getTranType(),
                    record.getStatus(),
                    "input-topic",
                    record.getId()
            );

            System.out.println("Inserted into output table: " + record);

        } catch (Exception e) {
            System.out.println("DB Insert failed: " + e.getMessage());
        }
    }
}