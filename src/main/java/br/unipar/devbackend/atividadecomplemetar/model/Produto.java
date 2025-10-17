package br.unipar.devbackend.atividadecomplemetar.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
@Getters
@Setters
@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private BigDecimal preco;
