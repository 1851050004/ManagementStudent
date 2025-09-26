package com.anh.ManagementStudent.school;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class SchoolService {
    
    private final SchoolRepository repository;
    private final SchoolMapper mapper;

    public SchoolService(SchoolRepository repository, SchoolMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public SchoolDto saveSchool(SchoolDto dto) {
        var school = mapper.toSchool(dto);
        repository.save(school);

        return dto;
    }

    public List<SchoolDto> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toSchoolDto)
                .collect(Collectors.toList());
    }


}
