package com.example.ffeoentorno.dominio;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad que representa a un Empleado en el sistema.
 */
@Entity
@Table(name = "empleados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @Column(nullable = false, unique = true)
    @jakarta.validation.constraints.NotBlank(message = "El email no puede estar vacío")
    @jakarta.validation.constraints.Email(message = "El email debe ser válido")
    private String email;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "El salario no puede ser nulo")
    @jakarta.validation.constraints.Positive(message = "El salario debe ser positivo")
    private Double salario;
}
