package site.kroaddy.api.soccer.schedule.service;

import java.util.List;

import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.schedule.domain.ScheduleDTO;

public interface ScheduleService {
    Messenger save(ScheduleDTO schedule);

    Messenger update(ScheduleDTO schedule);

    Messenger delete(String id);

    Messenger findById(String id);

    Messenger findAll();

    Messenger saveAll(List<ScheduleDTO> schedules);

    Messenger findByKeyword(String keyword);
}
