package org.example.taskbackend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TYPE_PARAM")
public class TypeParam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TPAR")
    private Long id;
    @ManyToOne
    @JoinColumn(name = "PARID", nullable = true)
    private TypeParam parent;

    @Column(name = "NAME_TPARAM")
    private String name;

    @Column(name = "CODE_TPARAM")
    private String code;

    @Column(name = "DISCRIPT")
    private String description;
}
