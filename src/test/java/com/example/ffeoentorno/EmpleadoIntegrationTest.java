package com.example.ffeoentorno;

import com.example.ffeoentorno.dominio.Empleado;
import com.example.ffeoentorno.repositorio.EmpleadoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Prueba de integración para el controlador EmpleadoController.
 * Comprueba el flujo completo desde el endpoint hasta la base de datos (H2 en
 * memoria para pruebas).
 */
@SpringBootTest
@AutoConfigureMockMvc
public class EmpleadoIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        empleadoRepository.deleteAll();
    }

    @Test
    @DisplayName("Prueba de flujo completo: Crear y Consultar Empleado")
    void testCrearYConsultarEmpleado() throws Exception {
        Empleado empleado = Empleado.builder()
                .nombre("Integracion")
                .email("int@test.com")
                .salario(3000.0)
                .build();

        // Crear (POST)
        mockMvc.perform(post("/empleados")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(empleado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Integracion"));

        // Listar (GET)
        mockMvc.perform(get("/empleados"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].email").value("int@test.com"));
    }

    @Test
    @DisplayName("Prueba de validación: Email inválido")
    void testValidationError() throws Exception {
        Empleado empleadoInvalido = Empleado.builder()
                .nombre("")
                .email("no-es-email")
                .salario(-10.0)
                .build();

        mockMvc.perform(post("/empleados")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(empleadoInvalido)))
                .andExpect(status().isBadRequest());
    }
}
