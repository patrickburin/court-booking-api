package com.courtbooking.court;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourtServiceTest {

    @Mock
    private CourtRepository courtRepository;

    @InjectMocks
    private CourtService courtService;

    @Test
    void shouldReturnCourtWhenItExists() {
        Court court = new Court();
        when(courtRepository.findById(1L)).thenReturn(Optional.of(court));

        Court result = courtService.findById(1L);

        assertSame(court, result);
    }

    @Test
    void shouldThrowWhenCourtDoesNotExist() {
        when(courtRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CourtNotFoundException.class, () -> courtService.findById(99L));
    }

    @Test
    void shouldDeactivateCourtAndSaveIt() {
        Court court = new Court();
        when(courtRepository.findById(1L)).thenReturn(Optional.of(court));
        when(courtRepository.save(court)).thenReturn(court);

        courtService.deactivate(1L);

        assertFalse(court.isActive());
        verify(courtRepository).save(court);
    }
}
