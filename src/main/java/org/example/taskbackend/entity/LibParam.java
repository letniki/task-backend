package org.example.taskbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "LIB_PARAM")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibParam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_LPAR")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ID_TPAR", nullable = true)
    private TypeParam typeParam;

    @Column(name = "NAME_CODE", length = 100)
    private String code;

    @Column(name = "NAME_PARAM", length = 1000)
    private String name;

    @Column(name = "DISCRIPT", length = 2000)
    private String description;
}
