package site.kroaddy.api.soccer.schedule.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.common.domain.Messenger;
import site.kroaddy.api.soccer.schedule.domain.ScheduleDTO;
import site.kroaddy.api.soccer.schedule.repository.ScheduleRepository;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImplement implements ScheduleService {
    private final ScheduleRepository scheduleRepository;

    @Override
    public Messenger save(ScheduleDTO schedule) {
        scheduleRepository.save(schedule);
        return Messenger.builder()
                .code(200)
                .message("Schedule saved successfully")
                .build();
    }

    @Override
    public Messenger saveAll(List<ScheduleDTO> schedules) {
        return scheduleRepository.saveAll(schedules);
    }

    @Override
    public Messenger update(ScheduleDTO schedule) {
        return scheduleRepository.update(schedule);
    }

    @Override
    public Messenger delete(String id) {
        return scheduleRepository.delete(id);
    }

    @Override
    public Messenger findById(String id) {
        return scheduleRepository.findById(id);
    }

    @Override
    public Messenger findAll() {
        scheduleRepository.findAll();
        return Messenger.builder()
                .code(200)
                .message("All schedules found successfully")
                .build();
    }

    @Override
    public Messenger findByKeyword(String keyword) {
        System.out.println("[Schedule] 검색어: " + keyword);
        return Messenger.builder()
                .code(200)
                .message("Schedule search by keyword: " + keyword)
                .build();
    }
}
