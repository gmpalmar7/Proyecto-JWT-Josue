package org.generation.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="directions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Directions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    private Long id;
    @Column(nullable = false)
    private String street;
    @Column(nullable = false)
    private String suburb;
    @Column(nullable = false)
    private String ZipCode;
    @Column(nullable = false)
    private String Country;

    @ManyToOne
    @JoinColumn(name="user_id", nullable = false)
    private Users user;
}
