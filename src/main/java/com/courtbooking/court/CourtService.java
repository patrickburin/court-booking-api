package com.courtbooking.court;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourtService {

    private final CourtRepository courtRepository;

    public Court create(String name, CourtType type, double hourlyPrice) {
        Court court = new Court();
        court.setName(name);
        court.setType(type);
        court.setHourlyPrice(hourlyPrice);
        return courtRepository.save(court);
    }

    public List<Court> findAll() {
        return courtRepository.findAll();
    }

    public Court findById(Long id) {
        return courtRepository.findById(id)
                .orElseThrow(() -> new CourtNotFoundException(id));
    }

    public Court deactivate(Long id) {
        Court court = findById(id);
        court.setActive(false);
        return courtRepository.save(court);
    }
}
