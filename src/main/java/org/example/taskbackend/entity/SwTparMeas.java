package org.example.taskbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SW_TPAR_MEAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SwTparMeas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SW_TPMEA")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ID_TPAR")
    private TypeParam typeParam;

    @ManyToOne
    @JoinColumn(name = "ID_MEA")
    private Measure measure;
}
