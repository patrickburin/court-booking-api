package com.courtbooking.court;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourtServiceTest {

    @Mock
    private CourtRepository courtRepository;

    @InjectMocks
    private CourtService courtService;

    @Test
    void findByIdShouldReturnCourtWhenItExists() {
        Court court = new Court();
        when(courtRepository.findById(1L)).thenReturn(Optional.of(court));

        Court result = courtService.findById(1L);

        assertSame(court, result);
    }

    @Test
    void findByIdShouldThrowWhenCourtDoesNotExist() {
        when(courtRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CourtNotFoundException.class, () -> courtService.findById(99L));
    }

    @Test
    void createShouldSaveActiveCourtWithGivenData() {
        when(courtRepository.save(any(Court.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Court result = courtService.create("Sand Court 1", CourtType.SAND, 80.0);

        assertEquals("Sand Court 1", result.getName());
        assertEquals(CourtType.SAND, result.getType());
        assertEquals(80.0, result.getHourlyPrice(), 0.001);
        assertTrue(result.isActive());
        verify(courtRepository).save(result);
    }

    @Test
    void deactivateShouldMarkCourtAsInactiveAndSave() {
        Court court = new Court();
        when(courtRepository.findById(1L)).thenReturn(Optional.of(court));
        when(courtRepository.save(court)).thenReturn(court);

        Court result = courtService.deactivate(1L);

        assertFalse(result.isActive());
        verify(courtRepository).save(court);
    }

    @Test
    void deactivateShouldThrowAndNotSaveWhenCourtDoesNotExist() {
        when(courtRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CourtNotFoundException.class, () -> courtService.deactivate(99L));

        verify(courtRepository, never()).save(any());
    }
}
