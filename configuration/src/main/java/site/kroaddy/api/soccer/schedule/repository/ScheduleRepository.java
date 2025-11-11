package site.kroaddy.api.soccer.schedule.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.schedule.domain.ScheduleDTO;

@Repository
public class ScheduleRepository {

    public Messenger save(ScheduleDTO scheduleDTO) {
        return Messenger.builder()
                .code(200)
                .message("Schedule saved successfully")
                .build();
    }

    public Messenger saveAll(List<ScheduleDTO> schedules) {
        return Messenger.builder()
                .code(200)
                .message("All schedules saved successfully")
                .build();
    }

    public Messenger update(ScheduleDTO schedule) {
        return Messenger.builder()
                .code(200)
                .message("Schedule updated successfully")
                .build();
    }

    public Messenger delete(String id) {
        return Messenger.builder()
                .code(200)
                .message("Schedule deleted successfully")
                .build();
    }

    public Messenger findById(String id) {
        return Messenger.builder()
                .code(200)
                .message("Schedule found successfully")
                .build();
    }

    public Messenger findAll() {
        return Messenger.builder()
                .code(200)
                .message("All schedules found successfully")
                .build();
    }
}
