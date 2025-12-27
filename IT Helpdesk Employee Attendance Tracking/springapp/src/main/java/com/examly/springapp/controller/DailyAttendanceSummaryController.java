package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService service;

    @PostMapping("/create")
    public ResponseEntity<DailyAttendanceSummary> createSummary(@RequestBody DailyAttendanceSummary summary) {
        DailyAttendanceSummary savedSummary = service.createSummary(summary);
        return ResponseEntity.ok(savedSummary);
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getSummariesByEmployeeId(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DailyAttendanceSummary> summaries = service.getSummariesByEmployeeId(id, pageable);
        return ResponseEntity.ok(summaries);
    }

    @GetMapping("/employee/code/{empCode}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getSummariesByEmployeeCodeAndDateRange(
            @PathVariable String empCode,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        Page<DailyAttendanceSummary> summaries = service.getSummariesByEmployeeCodeAndDateRange(empCode, start, end, pageable);
        return ResponseEntity.ok(summaries);
    }
}
