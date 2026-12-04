package chapter4.schedule.service;


import chapter4.schedule.dto.*;
import chapter4.schedule.dto.*;
import chapter4.schedule.entitiy.Schedule;
import chapter4.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    // 저장
    @Transactional
    public ScheduleCreateResponse save(@RequestBody ScheduleCreateRequest request) {
        Schedule schedule = new Schedule(
                request.getTitle(),
                request.getContent(),
                request.getAuthor(),
                request.getPassword()
        );
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return new ScheduleCreateResponse(
                savedSchedule.getId(),
                savedSchedule.getTitle(),
                savedSchedule.getContent(),
                savedSchedule.getAuthor(),
                savedSchedule.getPassword(),
                savedSchedule.getCreatedAt(),
                savedSchedule.getModifiedAt()
        );
    }

    // 다 건 조회
    @Transactional(readOnly = true)
    public List<ScheduleGetOneResponse> getAll(String author) {
        // 작성자가 없는 경우
        if (author == null) {
            List<Schedule> schedules = scheduleRepository.findAll();
            List<ScheduleGetOneResponse> dtos = new ArrayList<>();
            for (Schedule schedule : schedules) {
                ScheduleGetOneResponse dto = new ScheduleGetOneResponse(
                        schedule.getId(),
                        schedule.getTitle(),
                        schedule.getContent(),
                        schedule.getAuthor(),
                        schedule.getCreatedAt(),
                        schedule.getModifiedAt()
                );
                dtos.add(dto);
            }
            ;
            return dtos;
        }
        //작성자가 있는 경우
        List<Schedule> schedulesByAuthor = scheduleRepository.findAllByAuthor(author);
        List<ScheduleGetOneResponse> dtos = new ArrayList<>();
        for (Schedule schedule : schedulesByAuthor) {
            ScheduleGetOneResponse dto = new ScheduleGetOneResponse(
                    schedule.getId(),
                    schedule.getTitle(),
                    schedule.getContent(),
                    schedule.getAuthor(),
                    schedule.getCreatedAt(),
                    schedule.getModifiedAt()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    // 단 건 조회
    @Transactional(readOnly = true)
    public ScheduleGetOneResponse getOne(Long userId) {
        Schedule schedule = scheduleRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("없는 유저 입니다.")
        );
        return new ScheduleGetOneResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getAuthor(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }
 //.업데이트
    @Transactional
    public ScheduleUpdateResponse update(Long userId, ScheduleUpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("없는 유저 입니다.")
        );
        if(!ObjectUtils.nullSafeEquals(schedule.getPassword(),request.getPassword())){
            throw new IllegalStateException("비밀번호가 일치하지 않습니다");
        }
        schedule.update(
                request.getTitle(),
                request.getAuthor()
        );
        return new ScheduleUpdateResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getAuthor(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    //삭제
    @Transactional
    public void delete(Long userId,Long password) {

        Schedule schedule = scheduleRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("존재 하지 않는 일정 입니다.")
        );

        if(!ObjectUtils.nullSafeEquals(schedule.getPassword(),password))
            throw new IllegalStateException("비밀번호가 일치하지 않습니다");


        scheduleRepository.deleteById(userId);
    }
}