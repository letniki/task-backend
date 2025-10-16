package org.example.taskbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MEASURE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Measure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MEA")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "PARID", nullable = true)
    private Measure parent;

    @Column(name = "MEA_NAME", length = 100)
    private String name;

    @Column(name = "MEA_CODE", length = 30)
    private String code;

    @Column(name = "MEA_SHORT", length = 30)
    private String shortName;

    @Column(name = "DESCRIPTION", length = 100)
    private String description;
}
