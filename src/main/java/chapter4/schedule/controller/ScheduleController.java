package chapter4.schedule.controller;


import chapter4.schedule.dto.*;
import chapter4.schedule.dto.*;
import chapter4.schedule.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor

public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping("/schedules")
    public ResponseEntity<ScheduleCreateResponse> creatSchedule(@RequestBody ScheduleCreateRequest request) {
        ScheduleCreateResponse result = scheduleService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
    @GetMapping("/schedules")
    public ResponseEntity<List<ScheduleGetOneResponse>>getAllSchedule(@RequestParam(required = false) String author) {

        List<ScheduleGetOneResponse> result = scheduleService.getAll(author);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
    @GetMapping("/schedules/{userId}")
    public ResponseEntity<ScheduleGetOneResponse>getOne(@PathVariable Long userId) {
        ScheduleGetOneResponse result = scheduleService.getOne(userId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
    @PutMapping("/schedules/{userId}")
    public  ResponseEntity<ScheduleUpdateResponse> update(
            @PathVariable Long userId,
            @RequestBody ScheduleUpdateRequest request) {
        ScheduleUpdateResponse result = scheduleService.update(userId,request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
    @DeleteMapping("/schedules/{userId}")
    public ResponseEntity<Void> delete(@PathVariable Long userId, @RequestParam Long password) {
        scheduleService.delete(userId,password);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
