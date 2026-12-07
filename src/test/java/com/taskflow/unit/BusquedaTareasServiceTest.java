package com.taskflow.unit;

import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.TaskRepository;
import com.taskflow.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BusquedaTareasServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void buscarPorTitulo_ordenNoAlfabetico_devuelveOrdenAlfabetico() throws TaskValidationException {
        Task zebra = tarea(1L, "Zebra");
        Task api = tarea(2L, "API");
        when(repository.findByTitleContainingIgnoreCase("api")).thenReturn(List.of(zebra, api));

        assertEquals(List.of(api, zebra), service.buscarPorTitulo("api"));
    }

    @Test
    void buscarPorTitulo_recortaConsultaAntesDeBuscar() throws TaskValidationException {
        when(repository.findByTitleContainingIgnoreCase("api")).thenReturn(List.of());

        service.buscarPorTitulo("  api ");

        verify(repository).findByTitleContainingIgnoreCase("api");
    }

    @Test
    void buscarPorTitulo_consultaNula_lanzaValidacionSinConsultarRepositorio() {
        TaskValidationException exception = assertThrows(
                TaskValidationException.class, () -> service.buscarPorTitulo(null));

        assertEquals("El parámetro 'q' es obligatorio.", exception.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void buscarPorTitulo_consultaVacia_lanzaValidacionSinConsultarRepositorio() {
        TaskValidationException exception = assertThrows(
                TaskValidationException.class, () -> service.buscarPorTitulo("   "));

        assertEquals("El parámetro 'q' es obligatorio.", exception.getMessage());
        verifyNoInteractions(repository);
    }

    private Task tarea(Long id, String titulo) throws TaskValidationException {
        return new Task(id, titulo, "Descripción", TaskStatus.TODO, Priority.MED, 1L, 1L, null);
    }
}
