package org.example.taskbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SW_LPAR_TOBJ")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SwLparTobj {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SW_PAROBJ")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "PARID")
    private SwLparTobj parent;

    @ManyToOne
    @JoinColumn(name = "ID_TOBJ")
    private TypeObj typeObj;

    @ManyToOne
    @JoinColumn(name = "ID_LPAR")
    private LibParam libParam;

    @ManyToOne
    @JoinColumn(name = "ID_MEA")
    private Measure measure;
}
