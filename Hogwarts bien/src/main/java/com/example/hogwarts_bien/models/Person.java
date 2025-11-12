package com.example.hogwarts_bien.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "person")
@NoArgsConstructor
public class Person {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "house_id")
    private House house;

    public Person(Integer id, String firstName, String lastName, Integer houseId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.house = new House();
        this.house.setId(houseId);
    }
}