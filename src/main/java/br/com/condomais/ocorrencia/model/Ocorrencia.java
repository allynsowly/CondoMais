package br.com.condomais.ocorrencia.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

import br.com.condomais.apartamento.model.Apartamento;
import br.com.condomais.morador.model.Morador;
import br.com.condomais.ocorrencia.enums.OcorrenciaStatusEnum;

@Entity
@Table(name = "Ocorrencias")
@Data
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Protocolo", nullable = false, unique = true, length = 30)
    private String protocolo;

    @Column(name = "Titulo", length = 100)
    private String titulo;

    @Column(name = "Descricao", length = 1000)
    private String descricao;

    @Column(name = "Categoria", length = 40)
    private String categoria;

    @Column(name = "Local", length = 100)
    private String local;

    @Column(name = "Data_Registro")
    private LocalDateTime dataRegistro;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private OcorrenciaStatusEnum status;

    @ManyToOne
    @JoinColumn(name = "Apartamento")
    private Apartamento apartamento;

    @ManyToOne
    @JoinColumn(name = "Morador")
    private Morador morador;

    @ManyToOne
    @JoinColumn(name = "Responsavel")
    private Morador responsavel;
}