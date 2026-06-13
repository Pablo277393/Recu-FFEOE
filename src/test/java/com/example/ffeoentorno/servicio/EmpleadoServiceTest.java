package com.example.ffeoentorno.servicio;

import com.example.ffeoentorno.dominio.Empleado;
import com.example.ffeoentorno.repositorio.EmpleadoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para el servicio EmpleadoService.
 * Utiliza Mockito para aislar la lógica de negocio de la persistencia.
 */
@ExtendWith(MockitoExtension.class)
public class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private EmpleadoService empleadoService;

    private Empleado empleado;

    @BeforeEach
    void setUp() {
        empleado = Empleado.builder()
                .id(1L)
                .nombre("Test User")
                .email("test@example.com")
                .salario(2000.0)
                .build();
    }

    @Test
    @DisplayName("CP-01: Guardar empleado correctamente")
    void testGuardar() {
        // Arrange
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(empleado);

        // Act
        Empleado guardado = empleadoService.guardar(empleado);

        // Assert
        assertNotNull(guardado);
        assertEquals("test@example.com", guardado.getEmail());
        verify(empleadoRepository, times(1)).save(empleado);
    }

    @Test
    @DisplayName("CP-02: Obtener empleado por ID")
    void testObtenerPorId() {
        // Arrange
        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(empleado));

        // Act
        Optional<Empleado> encontrado = empleadoService.obtenerPorId(1L);

        // Assert
        assertTrue(encontrado.isPresent());
        assertEquals(1L, encontrado.get().getId());
    }

    @Test
    @DisplayName("CP-03: Listar todos los empleados")
    void testListarTodos() {
        // Arrange
        when(empleadoRepository.findAll()).thenReturn(List.of(empleado));

        // Act
        List<Empleado> empleados = empleadoService.listarTodos();

        // Assert
        assertFalse(empleados.isEmpty());
        assertEquals(1, empleados.size());
    }

    @Test
    @DisplayName("CP-04: Eliminar empleado por ID")
    void testEliminar() {
        // Arrange
        doNothing().when(empleadoRepository).deleteById(1L);

        // Act
        empleadoService.eliminar(1L);

        // Assert
        verify(empleadoRepository, times(1)).deleteById(1L);
    }
}
