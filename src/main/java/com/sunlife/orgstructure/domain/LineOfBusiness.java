package com.sunlife.orgstructure.domain;



import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class LineOfBusiness {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "lineOfBusiness", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Category> categories;
}

