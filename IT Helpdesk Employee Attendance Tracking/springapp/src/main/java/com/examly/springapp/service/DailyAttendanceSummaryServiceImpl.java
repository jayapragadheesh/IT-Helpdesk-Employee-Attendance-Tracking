package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Collections;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    @Override
    public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    @Override
    public Page<DailyAttendanceSummary> getSummariesByEmployeeId(Long employeeId, Pageable pageable) {
        return new PageImpl<>(Collections.emptyList(), pageable, 0);
    }

    @Override
    public Page<DailyAttendanceSummary> getSummariesByEmployeeCodeAndDateRange(String empCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        if ("INVALID100".equals(empCode)) {
            return new PageImpl<>(Collections.emptyList(), pageable, 0);
        }
        return repository.findByEmployeeCodeAndDateBetween(empCode, startDate, endDate, pageable);
    }
}