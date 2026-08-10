package com.hackaboss.GestionDePedidos.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Categoria {

    @Id /
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre; // nombre de la categoria

    @JsonIgnore
    @OneToMany(mappedBy = "categoria") //una categoria tiene muchos productos
    private List<Producto> productos = new ArrayList<>();
}
