package org.example.taskbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TYPE_OBJ")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TypeObj {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TOBJ")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "PARID", nullable = true)
    private TypeObj parent;

    @Column(name = "TOBJ_NAME", length = 200)
    private String name;

    @Column(name = "TOBJ_SHORT", length = 50)
    private String shortName;

    @Column(name = "TOBJ_CODE", length = 50)
    private String code;

    @Column(name = "DESCRIPT", length = 2000)
    private String description;
}
